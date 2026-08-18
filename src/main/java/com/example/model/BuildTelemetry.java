package com.example.model;

import java.time.LocalDateTime;

import com.example.enums.BuildStatus;
import com.example.enums.DeploymentEnv;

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
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "build_telemetry")
public class BuildTelemetry {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "project_id")
	private Project project;

	@Column(name = "commit_hash", length = 40)
	private String commitHash;

	@Enumerated(EnumType.STRING)
	@Column(name = "build_status", length = 20)
	private BuildStatus buildStatus;

	@Enumerated(EnumType.STRING)
	@Column(name = "deployment_env", length = 20)
	private DeploymentEnv deploymentEnv;

	@Column(name = "execution_time_seconds")
	private Integer executionTimeSeconds;

	@Column(name = "defect_count")
	private Integer defectCount = 0;

	@Column(name = "created_at")
	private LocalDateTime createdAt;

	@PrePersist
	protected void onCreate() {
		if (createdAt == null) {
			createdAt = LocalDateTime.now();
		}

		if (defectCount == null) {
			defectCount = 0;
		}
	}

	public BuildTelemetry() {
		super();
		// TODO Auto-generated constructor stub
	}

	public BuildTelemetry(Long id, Project project, String commitHash, BuildStatus buildStatus,
			DeploymentEnv deploymentEnv, Integer executionTimeSeconds, Integer defectCount, LocalDateTime createdAt) {
		super();
		this.id = id;
		this.project = project;
		this.commitHash = commitHash;
		this.buildStatus = buildStatus;
		this.deploymentEnv = deploymentEnv;
		this.executionTimeSeconds = executionTimeSeconds;
		this.defectCount = defectCount;
		this.createdAt = createdAt;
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

	public String getCommitHash() {
		return commitHash;
	}

	public void setCommitHash(String commitHash) {
		this.commitHash = commitHash;
	}

	public BuildStatus getBuildStatus() {
		return buildStatus;
	}

	public void setBuildStatus(BuildStatus buildStatus) {
		this.buildStatus = buildStatus;
	}

	public DeploymentEnv getDeploymentEnv() {
		return deploymentEnv;
	}

	public void setDeploymentEnv(DeploymentEnv deploymentEnv) {
		this.deploymentEnv = deploymentEnv;
	}

	public Integer getExecutionTimeSeconds() {
		return executionTimeSeconds;
	}

	public void setExecutionTimeSeconds(Integer executionTimeSeconds) {
		this.executionTimeSeconds = executionTimeSeconds;
	}

	public Integer getDefectCount() {
		return defectCount;
	}

	public void setDefectCount(Integer defectCount) {
		this.defectCount = defectCount;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

}
