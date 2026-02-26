package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.userEntity.UserOtp;


public interface UserOTPRepository extends JpaRepository<UserOtp, Integer>{
	UserOtp findByOtp(String otp);

}
