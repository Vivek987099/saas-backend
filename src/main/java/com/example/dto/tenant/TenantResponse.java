package com.example.dto.tenant;

import java.util.ArrayList;
import java.util.List;

import com.example.dto.project.ProjectResponse;
import com.example.dto.user.UserResponse;

public class TenantResponse {
	private Long tenant_id;
	private String name;
	private String subscriptionPlan = "STANDARD";
	private List<UserResponse> users = new ArrayList<>();
	private List<ProjectResponse> projects = new ArrayList<>();
	public TenantResponse() {
		super();
		// TODO Auto-generated constructor stub
	}
	public TenantResponse( Long id, String name, String subscriptionPlan, List<UserResponse> users,List<ProjectResponse> projects) {
		super();
		this.tenant_id = id;
		this.name = name;
		this.subscriptionPlan = subscriptionPlan;
		this.users = users;
		this.projects = projects;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getSubscriptionPlan() {
		return subscriptionPlan;
	}
	public void setSubscriptionPlan(String subscriptionPlan) {
		this.subscriptionPlan = subscriptionPlan;
	}
	public List<UserResponse> getUsers() {
		return users;
	}
	public void setUsers(List<UserResponse> users) {
		this.users = users;
	}
	public Long getTenant_id() {
		return tenant_id;
	}
	public void setTenant_id(Long tenant_id) {
		this.tenant_id = tenant_id;
	}
	public List<ProjectResponse> getProjects() {
		return projects;
	}
	public void setProjects(List<ProjectResponse> projects) {
		this.projects = projects;
	}
	
	
	
	
	
	
	

}
