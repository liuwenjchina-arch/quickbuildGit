/*
 * Copyright PMEase (c) 2005-2008,
 * Date: Dec 19, 2008
 * Time: 8:47:42 AM
 * All rights reserved.
 * 
 * Revision: $Id$
 */

package com.pmease.quickbuild.plugin.notifier.msn;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotEmpty;

import com.pmease.quickbuild.annotation.Editable;
import com.pmease.quickbuild.annotation.Password;
import com.pmease.quickbuild.annotation.ScriptApi;
import com.pmease.quickbuild.annotation.Scriptable;

@ScriptApi("Global setting for MSN notifier.")
public class MsnSetting {
	
	private String senderAccount;
	
	private String senderPassword;

	@Editable(order = 100, description = 
		"QuickBuild needs a MSN Messenger account in order to send out build notifications. "
			+ "For example: <b>quickbuild@hotmail.com</b>.<br>"
			+ "<strong>NOTE:</strong> Connecting through proxy is not yet supported.")
	@Email
	@NotEmpty
	@ScriptApi("Get the MSN account used to send MSN messages.")
	@Scriptable
	public String getSenderAccount() {
		return senderAccount;
	}

	public void setSenderAccount(String senderAccount) {
		this.senderAccount = senderAccount;
	}

	@Editable(order = 200)
	@Password
	@NotEmpty
	@ScriptApi("Get the password for above MSN account.")
	@Scriptable
	public String getSenderPassword() {
		return senderPassword;
	}

	public void setSenderPassword(String senderPassword) {
		this.senderPassword = senderPassword;
	}

}
