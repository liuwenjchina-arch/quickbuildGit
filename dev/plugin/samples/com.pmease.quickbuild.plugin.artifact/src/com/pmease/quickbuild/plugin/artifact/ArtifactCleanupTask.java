package com.pmease.quickbuild.plugin.artifact;

import java.io.File;
import java.util.Date;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

import org.hibernate.Query;
import org.hibernate.Session;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.pmease.quickbuild.CacheManager;
import com.pmease.quickbuild.Context;
import com.pmease.quickbuild.Quickbuild;
import com.pmease.quickbuild.ScriptEngine;
import com.pmease.quickbuild.entitymanager.BuildManager;
import com.pmease.quickbuild.entitymanager.BuildManager.BuildRunnable;
import com.pmease.quickbuild.entitymanager.ConfigurationManager;
import com.pmease.quickbuild.extensionpoint.MaintenanceTask;
import com.pmease.quickbuild.model.Build;
import com.pmease.quickbuild.model.Configuration;
import com.pmease.quickbuild.persistence.SessionManager;
import com.pmease.quickbuild.setting.configuration.artifactcleanup.ArtifactCleanupStrategy;
import com.pmease.quickbuild.setting.configuration.artifactcleanup.ReserveArtifactsByBuilds;
import com.pmease.quickbuild.setting.configuration.artifactcleanup.ReserveArtifactsByDays;
import com.pmease.quickbuild.setting.configuration.artifactstorage.ArtifactStorage;
import com.pmease.quickbuild.util.FileUtils;

public class ArtifactCleanupTask implements MaintenanceTask {

	private static final Logger logger = LoggerFactory.getLogger(ArtifactCleanupTask.class);
	
	private static final int BATCH_SIZE = 1000;
	
	@SuppressWarnings("unchecked")
	public void execute() {
		for (Long configurationId: CacheManager.instance.getConfigurations().keySet()) {
			Configuration configuration = ConfigurationManager.instance.load(configurationId);
			Context.push(configuration);
			try {
				ArtifactCleanupStrategy strategy = configuration.findArtifactCleanupStrategy();
				strategy = (ArtifactCleanupStrategy) ScriptEngine.instance.installInterpolator(strategy);
				boolean cleanupBuildLog = strategy.isCleanupBuildLog();
				
				if (strategy.getCount() != 0) {
					logger.info("Cleaning up artifacts for configuration '{}'...", configuration.getPathName());
					File configurationArtifactsDir = new File(configuration.getPublishDir(), Build.ARTIFACT_DIR);
					File lastCleanupBuildFile = new File(configurationArtifactsDir, "last_cleanup_build");
					final AtomicLong lastCleanupId = new AtomicLong(0);
					if (lastCleanupBuildFile.exists()) {
						try {
							lastCleanupId.set(Long.parseLong(FileUtils.readFileAsString(lastCleanupBuildFile)));

							Build latestBuild = CacheManager.instance.getLatestBuild(configuration.getId());
							if (latestBuild != null && latestBuild.getId() < lastCleanupId.get())
								lastCleanupId.set(0);
							
						} catch (Exception e) {
							logger.warn("Error reading last cleanup file, will use 0 as last cleanup build id.", e);
						}
					}
					
					final ArtifactStorage artifactStorage = configuration.findArtifactStorage();
					
					if (strategy instanceof ReserveArtifactsByBuilds) {
						List<Long> buildIds;
						try {
							Session session = SessionManager.openSession();
							Query query = session.createQuery("select id from Build where configuration=:configuration " +
									"and id>:lastCleanupId order by id");
							query.setParameter("configuration", configuration);
							query.setParameter("lastCleanupId", lastCleanupId.get());
							buildIds = query.list();
						} finally {
							SessionManager.closeSession();
						}
						
						int size = buildIds.size();
						int count = strategy.getCount();
						final String pattern = ((ReserveArtifactsByBuilds) strategy).getCleanupPatterns();
						if (size > count) {
							buildIds = buildIds.subList(0, size-count);
							Quickbuild.getInstance(BuildManager.class).doBatch(configuration, buildIds, new BuildRunnable() {

								@Override
								public void doFor(Build build) {
									Context.getLogger().info("Removing artifacts of build '{}'...", build.getVersion());
									artifactStorage.cleanupArtifacts(build, pattern);
									if (cleanupBuildLog)
										FileUtils.deleteFile(build.getLogFile());
									lastCleanupId.set(build.getId());
									Context.getLogger().info("Artifacts of build '{}' is removed", build.getVersion());
								}
								
							}, BATCH_SIZE);
						}
					} else {
						final String pattern = ((ReserveArtifactsByDays) strategy).getCleanupPatterns();
						List<Long> buildIds;
						try {
							Session session = SessionManager.openSession();
					        Query query = session.createQuery("select id from Build where configuration=:configuration " +
					        		"and beginDate<:date and id>:lastCleanupId order by id");
					        query.setParameter("configuration", configuration);
							long reserveMillis = 24L * 3600 * 1000 * strategy.getCount();
					        query.setParameter("date", new Date(System.currentTimeMillis()- reserveMillis));
							query.setParameter("lastCleanupId", lastCleanupId.get());
							buildIds = query.list();
						} finally {
							SessionManager.closeSession();
						}
						Quickbuild.getInstance(BuildManager.class).doBatch(configuration, buildIds, new BuildRunnable() {

							@Override
							public void doFor(Build build) {
								Context.getLogger().info("Removing artifacts of build '{}'...", build.getVersion());
								artifactStorage.cleanupArtifacts(build, pattern);
								if (cleanupBuildLog)
									FileUtils.deleteFile(build.getLogFile());
								Context.getLogger().info("Artifacts of build '{}' is removed.", build.getVersion());
								lastCleanupId.set(build.getId());
							}
							
						}, BATCH_SIZE);
						
					}
					FileUtils.writeFile(lastCleanupBuildFile, String.valueOf(lastCleanupId.get()));
				}
				Thread.yield();
			} catch (Exception e) {
				logger.error("Error cleaning up artifacts of configuration '" + configuration.getPathName() + "'.", e);
			} finally {
				Context.pop();
			}
		}
	}

}
