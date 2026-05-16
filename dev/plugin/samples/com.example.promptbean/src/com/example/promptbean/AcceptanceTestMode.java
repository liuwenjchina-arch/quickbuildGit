package com.example.promptbean;

import java.util.List;

import javax.validation.constraints.Size;

import com.pmease.quickbuild.annotation.Choices;
import com.pmease.quickbuild.annotation.Editable;

@Editable(name="Acceptance Test", order=200)
public class AcceptanceTestMode implements TestMode {
	private static final long serialVersionUID = 1L;
	
	private List<String> components;
	
	@Editable(description="Select components for acceptance test.")
	@Choices({"Component C", "Component D"})
	@Size(min=1)
	public List<String> getComponents() {
		return components;
	}

	public void setComponents(List<String> components) {
		this.components = components;
	}

}
