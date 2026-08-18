package com.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.model.Tenant;

public interface TenantRepository extends JpaRepository<Tenant,Long>{

}
