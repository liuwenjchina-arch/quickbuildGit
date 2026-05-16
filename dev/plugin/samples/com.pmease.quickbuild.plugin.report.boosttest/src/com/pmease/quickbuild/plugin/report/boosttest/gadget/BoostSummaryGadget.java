package com.pmease.quickbuild.plugin.report.boosttest.gadget;

import com.pmease.quickbuild.annotation.Editable;
import com.pmease.quickbuild.extensionpoint.support.GadgetCategory;
import com.pmease.quickbuild.plugin.report.xunit.gadget.XUnitSummaryGadget;

@Editable(name="Boost Test Summary", category=GadgetCategory.UNIT_TEST_REPORTS)
public class BoostSummaryGadget extends XUnitSummaryGadget {

	private static final long serialVersionUID = 1L;

}
