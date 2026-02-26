package com.kodnest.Project.controllers;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kodnest.Project.entities.User;
import com.kodnest.Project.services.AuthService;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class AuthController {

	@Autowired
	AuthService authService;
	
	public Map<String, String> login(@RequestBody Map<String, String> request) {
		String username = request.get("username");
		String password = request.get("password");
		User authenticatedUser = authService.authenticate(username, password);
		
		Map<String, String> response = new HashMap<>();
		response.put("username", authenticatedUser.getUsername());
		response.put("successMessage", "Login successfull");
		
		return response;
	}
}
