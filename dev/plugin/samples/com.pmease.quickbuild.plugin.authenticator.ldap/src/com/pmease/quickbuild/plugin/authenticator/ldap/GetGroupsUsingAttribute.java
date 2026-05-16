package com.pmease.quickbuild.plugin.authenticator.ldap;

import javax.validation.constraints.NotEmpty;

import com.pmease.quickbuild.annotation.Editable;
import com.pmease.quickbuild.annotation.Scriptable;

@Editable(order=200)
public class GetGroupsUsingAttribute extends GroupRetrievalStrategy {

	private static final long serialVersionUID = 1L;
	
	private String userGroupsAttribute;

	@Editable(order=100, description=
		"Specifies name of the attribute inside the user entry whose value contains distinguished " + 
        "names of belonging groups.")
    @Scriptable
    @NotEmpty
	public String getUserGroupsAttribute() {
		return userGroupsAttribute;
	}

	public void setUserGroupsAttribute(String userGroupsAttribute) {
		this.userGroupsAttribute = userGroupsAttribute;
	}
	
}
