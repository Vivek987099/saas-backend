package com.example.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.example.dto.api.ApiResponse;
import com.example.dto.project.ProjectRequest;
import com.example.dto.project.ProjectResponse;
import com.example.model.Project;
import com.example.model.Tenant;
import com.example.repository.ProjectRepository;
import com.example.repository.TenantRepository;

@Service
public class ProjectService {

	@Autowired
	private ProjectRepository projectRepository;
	@Autowired
	private TenantRepository tenantRepository;

	public List<ProjectResponse> index() {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		CustomUserDetails user = (CustomUserDetails) authentication.getPrincipal();
		List<Project> projects = projectRepository.findByTenant(user.getTenant());
		return ProjectResponse.convertToProjectResponseList(projects);
	}

	public ApiResponse<?> store(ProjectRequest projectRequest) {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		CustomUserDetails user = (CustomUserDetails) authentication.getPrincipal();
		Project project = new Project();
		project.setName(projectRequest.getName());
		project.setDescription(projectRequest.getDescription());
		project.setTenant(user.getTenant());
		Project savedProject = projectRepository.save(project);
		return new ApiResponse<>(true, "Project created successfully", ProjectResponse.convertToProjectResponse(savedProject));
	}

}
