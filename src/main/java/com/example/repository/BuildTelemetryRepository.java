package com.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.model.BuildTelemetry;

public interface BuildTelemetryRepository extends JpaRepository<BuildTelemetry, Long>{

}
