package com.example.demo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Department {

	 int deptId;
	 String deptName;
	 
	 void work() {
		 System.out.println("Department is active.");
	 }
	 void deptDetails() {
		 System.out.println("Department Id: " + deptId);
		 System.out.println("Department Name: " + deptName);
		 
		 
	 }
	 public Department(@Value("${department.deptId}") int deptId,
			   @Value("${department.deptName}") String deptName) {
		super();
		this.deptId = deptId;
		this.deptName = deptName;
	 }
}
