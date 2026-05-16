package com.example.myplugin;

import com.pmease.quickbuild.Context;
import com.pmease.quickbuild.annotation.Editable;
import com.pmease.quickbuild.stepsupport.Step;

@Editable(category="examples", name="say hello world", 
		description="This step simply prints \"hello world\" into the build log.")
public class MyStep extends Step {

	private static final long serialVersionUID = 1L;
	
	@Override
	public void run() {
		Context.getLogger().info("hello world");
	}

}
