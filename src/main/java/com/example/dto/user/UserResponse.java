package com.example.dto.user;

import java.util.ArrayList;
import java.util.List;

import com.example.enums.UserRole;
import com.example.model.User;

public class UserResponse {

	private String email;
	private UserRole role;

	public UserResponse() {
		super();
		// TODO Auto-generated constructor stub
	}

	public UserResponse(String email, UserRole role) {
		super();
		this.email = email;
		this.role = role;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public UserRole getRole() {
		return role;
	}

	public void setRole(UserRole role) {
		this.role = role;
	}

//	RESPONSE DTO
	public static List<UserResponse> convertToUserResponsesList(List<User> users) {

		List<UserResponse> usersList = new ArrayList<>();

		for (User user : users) {
			usersList.add(new UserResponse(user.getEmail(), user.getRole()));
		}

		return usersList;
	}

}
