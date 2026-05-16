package com.pmease.quickbuild.plugin.report.boosttest;

import com.pmease.quickbuild.annotation.Editable;
import com.pmease.quickbuild.plugin.report.xunit.aggregator.XUnitAggregator;

@Editable(name = "Boost Report", description = "Aggregate all boost metrics from child configurations.")
public class BoostAggregator extends XUnitAggregator {

	private static final long serialVersionUID = 1L;
}
