package com.example.dto.tenant;

import com.example.dto.user.UserRequest;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class TenantRequest {
	
	@NotBlank(message = "Tenant name is required")
	private String name;
	
	@NotNull(message = "User is required")
	@Valid
	private UserRequest user;
	

	
	public TenantRequest() {
		super();
		// TODO Auto-generated constructor stub
	}
	


	public String getName() {
		return name;
	}



	public void setName(String name , UserRequest user) {
		this.name = name;
		this.user = user;
	}



	public TenantRequest(String name) {
		super();
		this.name = name;
	}



	public UserRequest getUser() {
		return user;
	}



	public void setUser(UserRequest user) {
		this.user = user;
	}
	
	
	

}
