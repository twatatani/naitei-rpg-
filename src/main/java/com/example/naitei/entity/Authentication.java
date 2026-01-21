package com.example.naitei.entity;

import org.jspecify.annotations.Nullable;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.userdetails.User;

import lombok.Getter;
import lombok.Setter;

@Getter 

public class Authentication extends User{
	
	@Setter
	private int userId;
	private final String authority;
	private final String displayname;
	
	@Setter
	private boolean firstLoginFlag;
	
	
	public Authentication(int userId, String username, 
			@Nullable String password, 
			String authority, String displayname, boolean firstLoginFlag) {
		super(username, password,  AuthorityUtils.createAuthorityList(authority));
		this.userId = userId;
		this.authority = authority;
		this.displayname = displayname;
		this.firstLoginFlag = firstLoginFlag;
		
	}
	
	public String getDisplayname() {
		return displayname;
	}

}
