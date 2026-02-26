package com.kodnest.Auth.service;

import org.springframework.stereotype.Service;

import com.kodnest.Auth.DTO.UserRequest;
import com.kodnest.Auth.Entity.Role;
import com.kodnest.Auth.Entity.User;
import com.kodnest.User.Repo.UserRepository;

@Service
public class AuthService {

	UserRepository userRepo;

	public AuthService(UserRepository userRepo) {
		this.userRepo = userRepo;
	}
	
	public String authUser(UserRequest userReq) {
		
		User user = userRepo.findByName(userReq.getName()).orElse(null);
				
				if(user.getPassword().equals(userReq.getPassword())) {
					if(user.getRole() == Role.ADMIN) {
						return "Welcome Admin";
					} else {
						return "Welcome User";
					}
				} 
				else {
					return "Invalid Credentials";
				}
		
	}
}
