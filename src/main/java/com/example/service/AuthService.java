package com.example.service;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Service;

import com.example.dto.login.LoginRequest;
import com.example.dto.user.UserResponse;
import com.example.model.User;
import com.example.service.jwt.JwtService;




@Service
public class AuthService {
	
	@Autowired
	private AuthenticationManager authenticationManager;
	
	@Autowired
	private JwtService jwtService;
	
	public ResponseEntity<?> login(LoginRequest loginRequest) {
		 Authentication authentication=  authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword()));
		
		  CustomUserDetails  customUserDetails=(CustomUserDetails)  authentication.getPrincipal();
		  		 User user= customUserDetails.getUser();
		  		 String token=  jwtService.generateToken(user);
		  		 Map<String, Object> response = Map.of(
		  				 "statue",true,
		  				 "message","Login successfully",
		  				 "token",token,
		  				 "user",new UserResponse(user.getEmail(), user.getRole())
		  				 );
		  		 
		return ResponseEntity.ok(response);
	}
	
	

}
