package com.example.model;

import java.time.LocalDate;

import com.example.enums.SprintStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "sprints")
public class Sprint {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "project_id")
	private Project project;

	@Column(name = "sprint_name", nullable = false, length = 100)
	private String sprintName;

	@Column(name = "start_date", nullable = false)
	private LocalDate startDate;

	@Column(name = "end_date", nullable = true)
	private LocalDate endDate;

	@Column(name = "planned_points")
	private Integer plannedPoints = 0;

	@Column(name = "completed_points")
	private Integer completedPoints = 0;

	@Enumerated(EnumType.STRING)
	@Column(name = "status", length = 20)
	private SprintStatus status = SprintStatus.PLANNED;

	public Sprint() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Sprint(Long id, Project project, String sprintName, LocalDate startDate, LocalDate endDate,
			Integer plannedPoints, Integer completedPoints, SprintStatus status) {
		super();
		this.id = id;
		this.project = project;
		this.sprintName = sprintName;
		this.startDate = startDate;
		this.endDate = endDate;
		this.plannedPoints = plannedPoints;
		this.completedPoints = completedPoints;
		this.status = status;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Project getProject() {
		return project;
	}

	public void setProject(Project project) {
		this.project = project;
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

	public SprintStatus getStatus() {
		return status;
	}

	public void setStatus(SprintStatus status) {
		this.status = status;
	}

}
