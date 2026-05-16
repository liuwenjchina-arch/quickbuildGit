/*
 * Copyright PMEase (c) 2005 - 2009,
 * Date: Jun 4, 2009 4:19:55 PM
 * All rights reserved.
 *
 * Revision: $Id$
 *
 */

package com.pmease.quickbuild.plugin.artifact;

import org.apache.wicket.markup.ComponentTag;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.panel.Panel;

import com.pmease.quickbuild.Context;
import com.pmease.quickbuild.model.Build;
import com.pmease.quickbuild.security.ConfigurationPermission;
import com.pmease.quickbuild.security.SecurityHelper;
import com.pmease.quickbuild.web.component.icon.FontAwesomeIcon;
import com.pmease.quickbuild.web.component.icon.SvgIcon;

@SuppressWarnings("serial")
public class ArtifactOverviewPanel extends Panel {

	public ArtifactOverviewPanel(String panelId) {
		super(panelId);

		WebMarkupContainer downloadLink = new WebMarkupContainer("download") {

			@Override
			protected void onComponentTag(ComponentTag tag) {
				super.onComponentTag(tag);
				tag.put("href", Context.getConfiguration().findArtifactStorage()
						.getUrl(Context.getBuild(), Build.ARTIFACT_DIR, "**", true));
			}

			@Override
			protected void onConfigure() {
				super.onConfigure();
				setVisible(SecurityHelper.hasPermission(ConfigurationPermission.BATCH_DOWNLOAD_ARTIFACTS.name()));
			}

		};
		downloadLink.add(new SvgIcon("icon", FontAwesomeIcon.fa_download));
		add(downloadLink);
		add(new ArtifactPanel("content"));
	}
}
