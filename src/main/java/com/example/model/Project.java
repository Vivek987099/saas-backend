package com.example.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "project")
public class Project {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "name", nullable = false, length = 100)
	private String name;

	@Column(name = "description", columnDefinition = "TEXT")
	private String description;

	@Column(name = "created_at")
	private LocalDateTime createdAt;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "tenant_id")
	private Tenant tenant;

	@OneToMany(mappedBy = "project", fetch = FetchType.LAZY)
	private List<BuildTelemetry> buildTelemetries = new ArrayList<>();

	@OneToMany(mappedBy = "project", fetch = FetchType.LAZY)
	private List<HaisdmMetrics> haisdmMetrics = new ArrayList<>();

	@OneToMany(mappedBy = "project", fetch = FetchType.LAZY)
	private List<Sprint> sprints = new ArrayList<>();

	@PrePersist
	protected void onCreate() {
		if (createdAt == null) {
			createdAt = LocalDateTime.now();
		}
	}

	public Project() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Project(Long id, String name, String description, LocalDateTime createdAt, Tenant tenant,
			List<BuildTelemetry> buildTelemetries, List<HaisdmMetrics> haisdmMetrics, List<Sprint> sprints) {
		super();
		this.id = id;
		this.name = name;
		this.description = description;
		this.createdAt = createdAt;
		this.tenant = tenant;
		this.buildTelemetries = buildTelemetries;
		this.haisdmMetrics = haisdmMetrics;
		this.sprints = sprints;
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

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public Tenant getTenant() {
		return tenant;
	}

	public void setTenant(Tenant tenant) {
		this.tenant = tenant;
	}

	public List<BuildTelemetry> getBuildTelemetries() {
		return buildTelemetries;
	}

	public void setBuildTelemetries(List<BuildTelemetry> buildTelemetries) {
		this.buildTelemetries = buildTelemetries;
	}

	public List<HaisdmMetrics> getHaisdmMetrics() {
		return haisdmMetrics;
	}

	public void setHaisdmMetrics(List<HaisdmMetrics> haisdmMetrics) {
		this.haisdmMetrics = haisdmMetrics;
	}

	public List<Sprint> getSprints() {
		return sprints;
	}

	public void setSprints(List<Sprint> sprints) {
		this.sprints = sprints;
	}

}
