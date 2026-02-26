package com.example.demo;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.SpringApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SecondApppropertiesApplication {

	public static void main(String[] args) {
	ApplicationContext ac =	SpringApplication.run(SecondApppropertiesApplication.class, args);
	Employee emp = ac.getBean(Employee.class);
	emp.work();
	emp.details();
//	System.out.println("# - - - - - - - - - - - - - - - #");
//	Department dept = ac.getBean(Department.class);
//	dept.work();
//	dept.deptDetails();
	}

}
