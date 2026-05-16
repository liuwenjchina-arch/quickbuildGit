package com.pmease.quickbuild.plugin.report.boosttest.gadget;

import com.pmease.quickbuild.annotation.Editable;
import com.pmease.quickbuild.extensionpoint.support.GadgetCategory;
import com.pmease.quickbuild.plugin.report.xunit.gadget.XUnitAggregatedOverviewGadget;

@Editable(name = "Boost Aggregated Overview", category = GadgetCategory.UNIT_TEST_REPORTS)
public class BoostAggregatedOverviewGadget extends XUnitAggregatedOverviewGadget {

	private static final long serialVersionUID = 1L;

}
