package com.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.model.HaisdmMetrics;

public interface HaisdmMetricRepository extends JpaRepository<HaisdmMetrics, Long> {

}
