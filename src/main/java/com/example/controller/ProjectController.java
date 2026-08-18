package com.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.dto.api.ApiResponse;
import com.example.dto.project.ProjectRequest;
import com.example.service.ProjectService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/project")
public class ProjectController {
	
	@Autowired
	private ProjectService projectService;
	
	@GetMapping
	public ResponseEntity<ApiResponse<?>> index(){
		return ResponseEntity.ok(new ApiResponse<>(true, "All projects", projectService.index()));
	}
	
	@PostMapping
	public ResponseEntity<ApiResponse<?>> create(@Valid @RequestBody ProjectRequest projectRequest){
		return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<>(true, "Project created successfully", projectService.store(projectRequest)));
	}
	

}
