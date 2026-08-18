package com.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.model.Project;
import com.example.model.Tenant;

import java.util.List;


public interface ProjectRepository extends JpaRepository<Project, Long> {
	
	List<Project> findByTenant(Tenant tenant);

}
