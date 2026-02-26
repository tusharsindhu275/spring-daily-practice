package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.service.UserService;
import com.example.demo.userEntity.User;

@Controller
public class UserController {
	
	@Autowired
	UserService userServ;
	
	@GetMapping("/")
	public String displaySignUpPage() {
		return "index";
	}
	
	@PostMapping("/register")
	public String registerUser(@ModelAttribute User user) {
		userServ.register(user);
		System.out.println("Registration successfull");
		return "login";
	}
	
	@GetMapping("/login")
	public String displayLoginPage() {
		return "login";
	}
	
	@PostMapping("/login")
	public String loginUser(@RequestParam String emailId, @RequestParam String password) {
		boolean status = userServ.loginAndGenerateOTP(emailId, password);
		if(status == true) {
			return "otp";
		} else {
			return "loginfail";
		}
	}
	
	@PostMapping("/verifyOTP")
	public String verifyOTP(@RequestParam String otp) {
		boolean status = userServ.verifyOtp(otp);
		if(status == true) {
			return "homepage";
		} else {
			return "loginfail";
		}
	}

}
