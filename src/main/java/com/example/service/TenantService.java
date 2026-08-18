package com.example.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.dto.project.ProjectResponse;
import com.example.dto.tenant.TenantRequest;
import com.example.dto.tenant.TenantResponse;
import com.example.dto.user.UserRequest;
import com.example.dto.user.UserResponse;
import com.example.enums.UserRole;
import com.example.model.Tenant;
import com.example.model.User;
import com.example.repository.TenantRepository;
import jakarta.transaction.Transactional;

@Service
public class TenantService {

    private final PasswordEncoder passwordEncoder;

	@Autowired
	private TenantRepository tenantRepository;


    TenantService(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

	

	public List<TenantResponse> index() {
		List<Tenant> tenants = tenantRepository.findAll();
		List<TenantResponse> tenantResponses = new ArrayList<>();
		
		for (Tenant tenant : tenants) {
			tenantResponses.add(new TenantResponse(tenant.getId(), tenant.getName(), tenant.getSubscriptionPlan(),
					UserResponse.convertToUserResponsesList(tenant.getUsers()), ProjectResponse.convertToProjectResponseList(tenant.getProjects()) ));
		}
		
		return tenantResponses;
	}

	@Transactional
	public TenantResponse store(TenantRequest request) {
		UserRequest userRequest = request.getUser();
		Tenant tenant = new Tenant();
		User user = new User();
		tenant.setName(request.getName());
		user.setEmail(userRequest.getEmail());
		user.setRole(UserRole.ADMIN);
		user.setPasswordHash(passwordEncoder.encode(userRequest.getPassword()));
		tenant.addUser(user);
		Tenant savedTenant = tenantRepository.save(tenant);
		return new TenantResponse(tenant.getId(), savedTenant.getName(), savedTenant.getSubscriptionPlan(), UserResponse.convertToUserResponsesList(savedTenant.getUsers()),ProjectResponse.convertToProjectResponseList(savedTenant.getProjects()));
	}

}
