package com.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.dto.api.ApiResponse;
import com.example.dto.sprint.SprintRequest;
import com.example.service.SprintService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/sprint")
public class SprintController {
	
	@Autowired
	private SprintService sprintService;
	
	
	@PostMapping
	public ResponseEntity<?> store(@Valid @RequestBody SprintRequest sprintRequest){
		System.out.println("Controller active now");
		return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<>(true, "Sprint created successfully", sprintService.store(sprintRequest)));
		
	}
	
	

}
