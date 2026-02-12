package com.example.demo.service;


import org.springframework.stereotype.Service;

import com.example.demo.dto.UserRequest;
import com.example.demo.entity.User;
import com.example.demo.entity.enums.Role;
import com.example.demo.repositry.AuthenticationRepositry;


@Service
public class AuthenticationService {
	
	AuthenticationRepositry authenticationRepositry;
	
	public AuthenticationService(AuthenticationRepositry authenticationRepositry) {
		this.authenticationRepositry = authenticationRepositry;
	}
	
	public String verifyUser(UserRequest userRequest) {
		
		User user = authenticationRepositry.findByName(userRequest.getName()).orElse(null);
		
		if(user == null || !user.getPassword().equals(userRequest.getPassword()))
			return "invalid";
		
		return verifyRole(user);
	}
	
	public String verifyRole(User user) {
		
		if(user.getRole() == Role.ADMIN) {
			return "admin";
		}
		
		return "user";
	}
	
}
