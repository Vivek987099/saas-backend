package com.example.service;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.dto.sprint.SprintRequest;
import com.example.dto.sprint.SprintResponse;
import com.example.model.Project;
import com.example.model.Sprint;
import com.example.repository.ProjectRepository;
import com.example.repository.SprintRepository;


@Service
public class SprintService {
	
	@Autowired
	private SprintRepository sprintRepository;
	
	@Autowired
	private ProjectRepository projectRepository;
	
	public SprintResponse store(SprintRequest sprintRequest) {
		
		Project project = projectRepository.findById(sprintRequest.getProject_id()).orElseThrow(()-> new RuntimeException("Project not found"));
		
		Sprint sprint = new Sprint();
		sprint.setSprintName(sprintRequest.getSprintName());
		sprint.setProject(project);
		sprint.setStartDate(LocalDate.now());
		sprint.setEndDate(LocalDate.now());
		
		 Sprint savedSprint = sprintRepository.save(sprint);
		 
		 return SprintResponse.convertToSprintResponse(savedSprint);
		
		
	}

}
