package com.example.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.dto.api.ApiResponse;
import com.example.model.User;
import com.example.repository.UserRepository;

@RestController
@RequestMapping("/api/user")
public class DemoController {
	@Autowired
	UserRepository userRepository;
	
	@PostMapping
	public ResponseEntity<?> index(@RequestBody Map<String, String> objest){
		
		List<User> users = userRepository.findAll();
		
		return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<>(true, "User fetched successfully", users));
	}
	
//	public ResponseEntity<?> store(@RequestBody){
//		
//	}

}
