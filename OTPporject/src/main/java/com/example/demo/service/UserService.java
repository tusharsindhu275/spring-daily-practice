package com.example.demo.service;

import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.example.demo.repository.UserOTPRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.userEntity.User;
import com.example.demo.userEntity.UserOtp;

@Service
public class UserService {
    
	@Autowired
	UserRepository userRepo;
	
	@Autowired
	UserOTPRepository userOtpRepo;
	
	@Autowired
	JavaMailSender mailSender;
	
	public void register(User user) {
		userRepo.save(user);
	}
	
	public boolean loginAndGenerateOTP(String emailId, String password) {
		User user = userRepo.findByEmailId(emailId);
		if(user == null) {
			return false;
		}
		if(!user.getPassword().equals(password)) {
			return false;
		}
		
		int otpNum = new Random().nextInt(100000, 1000000);
		String otp = String.valueOf(otpNum);
		
		UserOtp userOtp = new UserOtp();
		userOtp.setOtp(otp);
		userOtp.setUserId(user.getId());
		userOtpRepo.save(userOtp);
		
		SimpleMailMessage message = new SimpleMailMessage();
		message.setTo(user.getEmailId());
		message.setSubject("Your Otp Code");
		message.setText("Hello " + user.getName()+ ". Your Otp code is: " + otp);
		mailSender.send(message);
		
		return true;
	}
	
	   public boolean verifyOtp(String otp) {
		   UserOtp userOtp = userOtpRepo.findByOtp(otp);
		   if(userOtp == null) {
			   return false;
		   } else {
			   return true;
		   }
	   }
}
