package com.example.dto.project;

import java.util.ArrayList;
import java.util.List;

import com.example.dto.user.UserResponse;
import com.example.model.Project;
import com.example.model.User;

public class ProjectResponse {
	private Long id;
	private String name;
	private String description;
	public ProjectResponse() {
		super();
		// TODO Auto-generated constructor stub
	}
	public ProjectResponse(Long id, String name, String description) {
		super();
		this.id = id;
		this.name = name;
		this.description = description;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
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
	
	public static List<ProjectResponse> convertToProjectResponseList(List<Project> projects) {
		List<ProjectResponse> projectList = new ArrayList<>();

		for (Project project : projects) {
			projectList.add(new ProjectResponse(project.getId(), project.getName(), project.getDescription()));
		}

		return projectList;
	}
	public static ProjectResponse convertToProjectResponse(Project project) {
		return new ProjectResponse(project.getId(), project.getName(), project.getDescription());
	}
	
	
}
