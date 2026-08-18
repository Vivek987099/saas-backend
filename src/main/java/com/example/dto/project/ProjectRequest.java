package com.example.dto.project;

import jakarta.validation.constraints.NotBlank;

public class ProjectRequest {
	@NotBlank(message = "name is required")
	private String name;
	@NotBlank(message = "description is required")
	private String description;
	public ProjectRequest() {
		super();
		// TODO Auto-generated constructor stub
	}
	public ProjectRequest(String name, String description) {
		super();
		this.name = name;
		this.description = description;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	
	

}
