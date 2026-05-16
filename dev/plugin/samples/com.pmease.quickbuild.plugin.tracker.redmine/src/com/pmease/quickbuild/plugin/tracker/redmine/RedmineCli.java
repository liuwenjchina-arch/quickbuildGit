package com.pmease.quickbuild.plugin.tracker.redmine;

import java.util.Collections;
import java.util.List;
import java.util.Map;

import org.dom4j.Document;
import org.dom4j.Element;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.google.common.base.Objects;
import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import com.google.common.collect.ImmutableMap;
import com.pmease.quickbuild.plugin.report.engine.util.XMLHelper;
import com.pmease.quickbuild.plugin.tracker.core.TrackerException;
import com.pmease.quickbuild.plugin.tracker.core.extensionpoint.Issue;
import com.pmease.quickbuild.util.OkHttpUtils;
import com.pmease.quickbuild.util.UrlUtils;

import okhttp3.Headers;

public class RedmineCli {
	private static final Logger logger = LoggerFactory.getLogger(RedmineCli.class);

	private final String host;
	private final String username;
	private final String password;
	private final String projectId;

	public RedmineCli(String username, String password, String host, String projectId) {
		this.host = host;
		this.projectId = projectId;
		this.username = username;
		this.password = password;
	}

	public static RedmineCli newInstance() {
		RedmineSetting setting = RedmineSetting.get();
		return new RedmineCli(setting.getUser(), setting.getPassword(), setting.getHost(), setting.getAssociatedProject());
	}

//	private String getIssueDocument(String id) {
//		logger.debug("Retriving issue " + id);
//		return getResponseText("/issues/" + id + ".xml");
//	}

	public Issue getIssue(String id) {
		logger.debug("Retriving issue " + id);

		String doc = getRestText("/issues/" + id + ".xml");
		return RedmineHelper.parseIssue(doc);
	}

	private Map<String, String> basicAuth() {
		return OkHttpUtils.basicAuth(username, password);
	}

	public Issue createIssue(Map<String, String> options) {
		Document doc = RedmineHelper.mapToIssueDocument(options);
		String url = UrlUtils.concatSegments(host, "/projects/" + projectId + "/issues.xml");

		String text = OkHttpUtils.post(url, OkHttpUtils.XML, doc.asXML(), basicAuth(), OkHttpUtils.STRING_TYPE);
		return RedmineHelper.parseIssue(text);
	}

	public List<String> getProjects() {
		return Collections.emptyList();
	}

	private Document getRestXML(String path) {
		return getRestXML(path, ImmutableMap.of());
	}

	private Document getRestXML(String path, Map<String, String> queryParams) {
		String xml = getRestText(path, queryParams);
		return XMLHelper.readXML(xml);
	}

	private String getRestText(String path) {
		return getRestText(path, ImmutableMap.of());
	}

	private String getRestText(String path, Map<String, String> queryParams) {
		String url = UrlUtils.concatSegments(host, path);
		Map<String, String> headers = ImmutableMap.<String, String>builder()
					.put("Accept", OkHttpUtils.XML.toString())
					.putAll(OkHttpUtils.basicAuth(username, password))
					.build();
		return OkHttpUtils.get(url, queryParams, Headers.of(headers), OkHttpUtils.STRING_TYPE);
	}

	private BiMap<Integer, String> getNamedEntities(String path, String elementName) {
		Document doc = getRestXML(path);
		BiMap<Integer, String> map = HashBiMap.<Integer, String>create();
		for (Object node : doc.getRootElement().elements(elementName)) {
			Element e = (Element) node;
			Integer id = Integer.valueOf(e.elementText("id"));
			String name = e.elementText("name");
			map.put(id, name);
		}

		return map;
	}

	public BiMap<Integer, String> getPriorities() {
		return getNamedEntities("/enumerations/issue_priorities.xml", "issue_priority");
	}

	public BiMap<Integer, String> getStatuses() {
		return getNamedEntities("/issue_statuses.xml", "issue_status");
	}

	public BiMap<Integer, String> getTrackers() {
		return getNamedEntities("/trackers.xml", "tracker");
	}

	public BiMap<Integer, String> getCustomFields() {
		return getNamedEntities("/custom_fields.xml", "custom_field");
	}

	public Integer findUserId(String name) {
		Document doc = this.getRestXML("/users.xml", ImmutableMap.of("name", name));
		for (Object each : doc.getRootElement().elements("user")) {
			Element e = (Element) each;
			String login = e.elementText("login");
			if (Objects.equal(login, name)) {
				return Integer.valueOf(e.elementText("id"));
			}
		}

		throw new TrackerException("Unable to find any user matching name like " + name);
	}
}
