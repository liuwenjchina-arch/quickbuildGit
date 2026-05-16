package com.pmease.quickbuild.plugin.scm.svn;

import com.pmease.quickbuild.annotation.ScriptApi;
import com.pmease.quickbuild.repositorysupport.Revision;

@ScriptApi("This class represents revision of a Subversion repository.")
public class SvnRevision extends Revision {

	private static final long serialVersionUID = 1L;

	private String value;
	
	private String kind;

	public SvnRevision(String value) {
		this.value = value;
	}
	
	@ScriptApi("Get revision of the repository.")
	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
	}

	@Override
	public String toString() {
		return value;
	}

	public String getKind() {
		return kind;
	}

	public void setKind(String kind) {
		this.kind = kind;
	}
	
}
