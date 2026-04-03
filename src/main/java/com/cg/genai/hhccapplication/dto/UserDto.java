package com.cg.genai.hhccapplication.dto;

import java.util.Set;
import java.util.UUID;

import com.cg.genai.hhccapplication.entity.Role;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.ToString;


public class UserDto {

	private UUID userId;
	private String username;
	private Set<Role> roles;
	
	public UserDto(UUID userId, String username, Set<Role> roles) {
		super();
		this.userId = userId;
		this.username = username;
		this.roles = roles;
	}
	

	public UUID getUserId() {
		return userId;
	}

	public void setUserId(UUID userId) {
		this.userId = userId;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public Set<Role> getRoles() {
		return roles;
	}

	public void setRoles(Set<Role> roles) {
		this.roles = roles;
	}
	
	
}
