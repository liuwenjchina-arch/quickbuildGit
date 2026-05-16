package com.pmease.quickbuild.plugin.report.boosttest.gadget;

import com.pmease.quickbuild.annotation.Editable;
import com.pmease.quickbuild.extensionpoint.support.GadgetCategory;
import com.pmease.quickbuild.plugin.report.xunit.gadget.XUnitAggregatedStatsGadget;

@Editable(name = "Boost Aggregated Stats", category = GadgetCategory.UNIT_TEST_STATISTICS)
public class BoostAggregatedStatsGadget extends XUnitAggregatedStatsGadget {
	private static final long serialVersionUID = 1L;
}
