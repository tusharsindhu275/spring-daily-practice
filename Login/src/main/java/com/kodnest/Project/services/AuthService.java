package com.kodnest.Project.services;

import org.springframework.stereotype.Service;

import com.kodnest.Project.entities.User;
import com.kodnest.Project.repositories.UserRepository;

@Service
public class AuthService {

	private UserRepository userRepository;
	
	public User authenticate(String username, String password) {
		User user = userRepository.findByUsername(username);
		
		if(user == null) {
			throw new RuntimeException("User not found");
		}
		
		if(!user.getPassword().equals(password)) {
			throw new RuntimeException("Invalid credentials");
		}
		
		return user;
	}
}
