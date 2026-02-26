package com.kodnest.Auth.controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.kodnest.Auth.DTO.UserRequest;
import com.kodnest.Auth.service.AuthService;

@RestController
public class AuthController {

	AuthService authService;

	public AuthController(AuthService authService) {
//		super();
		this.authService = authService;
	}
	
	@PostMapping("login")
	public String login(@RequestBody UserRequest userReq) {
		return "hi"; //authService.authUser(userReq);
	}
	
}
