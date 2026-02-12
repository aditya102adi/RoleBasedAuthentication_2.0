package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.dto.UserRequest;
import com.example.demo.service.AuthenticationService;

@Controller
public class UserController {

	AuthenticationService authenticationService;
	
	public UserController(AuthenticationService authenticationService) {
		this.authenticationService =  authenticationService;
	}
	
	
	@RequestMapping("/")
	public String home() {
		return "login";
	}
	
	
	@PostMapping("/login")
	public String login(@ModelAttribute UserRequest userRequest) {
		
		String message = authenticationService.verifyUser(userRequest);
		
		return message;
	}
	
	
}
