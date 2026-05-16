package com.pmease.quickbuild.plugin.tracker.redmine;

import com.pmease.quickbuild.annotation.Editable;
import com.pmease.quickbuild.extensionpoint.support.GadgetCategory;
import com.pmease.quickbuild.plugin.tracker.core.gadget.AbstractIssueGadget;

@Editable(name = "Redmine Issues", category = GadgetCategory.CHANGES_AND_ISSUES)
public class RedmineGadget extends AbstractIssueGadget {

	private static final long serialVersionUID = 1L;

}
