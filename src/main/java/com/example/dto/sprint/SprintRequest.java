package com.example.dto.sprint;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class SprintRequest {
	@NotNull(message = "Project id is required")
	private Long project_id;
	@NotBlank(message = "Sprint name is required")
	private String sprintName;
	public SprintRequest() {
		super();
		// TODO Auto-generated constructor stub
	}
	public SprintRequest(Long project_id, String sprintName) {
		super();
		this.project_id = project_id;
		this.sprintName = sprintName;
	}

	public String getSprintName() {
		return sprintName;
	}
	public void setSprintName(String sprintName) {
		this.sprintName = sprintName;
	}
	public Long getProject_id() {
		return project_id;
	}
	public void setProject_id(Long project_id) {
		this.project_id = project_id;
	}
	
	
	

}
