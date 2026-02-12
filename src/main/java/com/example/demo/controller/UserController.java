package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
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
	public String login(@ModelAttribute UserRequest userRequest, Model m) {
		
		String message = authenticationService.verifyUser(userRequest);
		
		// Sending the control in correct path
		if(message.equals("invalid")) {
			m.addAttribute("errorMessage", "Wrong Credentials. Try Again");
			return "login";
		}
		else if(message.equals("admin")) {
			return "admin";
		}
		else {
			return "user";
		}
	}
}
