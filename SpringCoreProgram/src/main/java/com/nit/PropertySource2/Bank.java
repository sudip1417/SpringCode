package com.nit.PropertySource2;

import org.springframework.beans.factory.annotation.Value;


public class Bank {
	
	@Value("${bankName}")
	private String bankName;
	
	@Value("${branchName}")
	private String branchName;
	
	@Value("${IFSCCode}")
	private String ifscCode;
	
	@Value("${branchLocation}")
	private String BranchLocation;
}
