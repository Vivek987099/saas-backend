package com.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.dto.api.ApiResponse;
import com.example.dto.tenant.TenantRequest;
import com.example.service.TenantService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/tenant")
public class TenantController {
	
	@Autowired
	private TenantService tenantService;
	
	@GetMapping
	public ResponseEntity<ApiResponse<?>> index(){
		return ResponseEntity.ok(new ApiResponse<>(true, "All Tenants", tenantService.index()));
	}
	
	@PostMapping("/register")
	public ResponseEntity<?> store(@Valid @RequestBody TenantRequest tenantRequest){
		return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<>(true, "Tenant created successfully", tenantService.store(tenantRequest)));
	}

}
