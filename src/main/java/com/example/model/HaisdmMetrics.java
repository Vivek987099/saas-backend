package com.example.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "haism_metrics")
public class HaisdmMetrics {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "project_id")
	private Project project;

	@Column(name = "time_to_market_days")
	private Integer timeToMarketDays;

	@Column(name = "software_quality_score", precision = 4, scale = 2)
	private BigDecimal softwareQualityScore;

	@Column(name = "scalability_score", precision = 4, scale = 2)
	private BigDecimal scalabilityScore;

	@Column(name = "customer_satisfaction_nps")
	private Integer customerSatisfactionNps;

	@Column(name = "reliability_uptime_percentage", precision = 5, scale = 2)
	private BigDecimal reliabilityUptimePercentage;

	@Column(name = "calculated_at")
	private LocalDateTime calculatedAt;

	@PrePersist
	protected void onCreate() {
		if (calculatedAt == null) {
			calculatedAt = LocalDateTime.now();
		}
	}

	public HaisdmMetrics() {
		super();
		// TODO Auto-generated constructor stub
	}

	public HaisdmMetrics(Long id, Project project, Integer timeToMarketDays, BigDecimal softwareQualityScore,
			BigDecimal scalabilityScore, Integer customerSatisfactionNps, BigDecimal reliabilityUptimePercentage,
			LocalDateTime calculatedAt) {
		super();
		this.id = id;
		this.project = project;
		this.timeToMarketDays = timeToMarketDays;
		this.softwareQualityScore = softwareQualityScore;
		this.scalabilityScore = scalabilityScore;
		this.customerSatisfactionNps = customerSatisfactionNps;
		this.reliabilityUptimePercentage = reliabilityUptimePercentage;
		this.calculatedAt = calculatedAt;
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

	public Integer getTimeToMarketDays() {
		return timeToMarketDays;
	}

	public void setTimeToMarketDays(Integer timeToMarketDays) {
		this.timeToMarketDays = timeToMarketDays;
	}

	public BigDecimal getSoftwareQualityScore() {
		return softwareQualityScore;
	}

	public void setSoftwareQualityScore(BigDecimal softwareQualityScore) {
		this.softwareQualityScore = softwareQualityScore;
	}

	public BigDecimal getScalabilityScore() {
		return scalabilityScore;
	}

	public void setScalabilityScore(BigDecimal scalabilityScore) {
		this.scalabilityScore = scalabilityScore;
	}

	public Integer getCustomerSatisfactionNps() {
		return customerSatisfactionNps;
	}

	public void setCustomerSatisfactionNps(Integer customerSatisfactionNps) {
		this.customerSatisfactionNps = customerSatisfactionNps;
	}

	public BigDecimal getReliabilityUptimePercentage() {
		return reliabilityUptimePercentage;
	}

	public void setReliabilityUptimePercentage(BigDecimal reliabilityUptimePercentage) {
		this.reliabilityUptimePercentage = reliabilityUptimePercentage;
	}

	public LocalDateTime getCalculatedAt() {
		return calculatedAt;
	}

	public void setCalculatedAt(LocalDateTime calculatedAt) {
		this.calculatedAt = calculatedAt;
	}

}
