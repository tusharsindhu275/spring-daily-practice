package com.example.demo.userEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="User")
public class User {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	 int id;
    
    @Column(name="Name")
	 String name;
    
    @Column(name="Phone_num")
	 int phone;
    
    @Column(name="Email_Id")
	 String emailId;
    
    @Column(name="Password")
	 String password;
    
	public User() {
		super();
		// TODO Auto-generated constructor stub
	}

	public User(int id, String name, int phone, String emailId, String password) {
		super();
		this.id = id;
		this.name = name;
		this.phone = phone;
		this.emailId = emailId;
		this.password = password;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getPhone() {
		return phone;
	}

	public void setPhone(int phone) {
		this.phone = phone;
	}

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}
	
    
    
}
