package com.example.dto.sprint;

import java.time.LocalDate;

import com.example.model.Sprint;

public class SprintResponse {
	private Long id;
	private String sprintName;
	private LocalDate startDate;
	private LocalDate endDate;
	private Integer plannedPoints = 0;
	private Integer completedPoints = 0;
	public SprintResponse() {
		super();
		// TODO Auto-generated constructor stub
	}
	public SprintResponse(Long id, String sprintName, LocalDate startDate, LocalDate endDate, Integer plannedPoints,
			Integer completedPoints) {
		super();
		this.id = id;
		this.sprintName = sprintName;
		this.startDate = startDate;
		this.endDate = endDate;
		this.plannedPoints = plannedPoints;
		this.completedPoints = completedPoints;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getSprintName() {
		return sprintName;
	}
	public void setSprintName(String sprintName) {
		this.sprintName = sprintName;
	}
	public LocalDate getStartDate() {
		return startDate;
	}
	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}
	public LocalDate getEndDate() {
		return endDate;
	}
	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}
	public Integer getPlannedPoints() {
		return plannedPoints;
	}
	public void setPlannedPoints(Integer plannedPoints) {
		this.plannedPoints = plannedPoints;
	}
	public Integer getCompletedPoints() {
		return completedPoints;
	}
	public void setCompletedPoints(Integer completedPoints) {
		this.completedPoints = completedPoints;
	}
	
	
	public static SprintResponse convertToSprintResponse(Sprint sprint) {
		return new SprintResponse(sprint.getId(), sprint.getSprintName(), sprint.getStartDate(), sprint.getEndDate(), sprint.getPlannedPoints(), sprint.getCompletedPoints());
	}

}
