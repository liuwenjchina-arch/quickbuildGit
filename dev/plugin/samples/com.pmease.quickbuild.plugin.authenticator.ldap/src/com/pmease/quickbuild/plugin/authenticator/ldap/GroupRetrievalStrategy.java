package com.pmease.quickbuild.plugin.authenticator.ldap;

import java.io.Serializable;

import javax.validation.constraints.NotEmpty;

import com.pmease.quickbuild.annotation.Editable;
import com.pmease.quickbuild.annotation.Scriptable;

public abstract class GroupRetrievalStrategy implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private String groupNameAttribute;

	@Editable(order=1000, description=
		 "Specifies the group name attribute inside the found group entry. " +
		 "Value of this attribute will be mapped to a QuickBuild group.")
    @Scriptable
	@NotEmpty
	public String getGroupNameAttribute() {
		return groupNameAttribute;
	}

	public void setGroupNameAttribute(String groupNameAttribute) {
		this.groupNameAttribute = groupNameAttribute;
	}
	
}
