package com.example.demo.controller;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.Jwts;


@RestController
@RequestMapping("/api")
public class JWTController {

	private final SecretKey SIGNING_KEY = Keys.secretKeyFor(SignatureAlgorithm.HS512);
	
	@GetMapping("/generate-token")
	public String generateToken(@RequestParam String username, @RequestParam String role) {
		String token = Jwts.builder()
				.setSubject(username)
				.claim("role", role)
				.setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis() + 3600000))
				.signWith(SIGNING_KEY)
				.compact();
		
		return "Token generated successfully: " + token;
	}

}