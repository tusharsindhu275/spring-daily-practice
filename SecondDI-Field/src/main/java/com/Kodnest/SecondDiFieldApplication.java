package com.Kodnest;

import org.springframework.boot.SpringApplication;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SecondDiFieldApplication {

	public static void main(String[] args) {
	ApplicationContext ac =	SpringApplication.run(SecondDiFieldApplication.class, args);
	Student st = ac.getBean(Student.class);
	st.study();
	st.useLaptop();
	}

}
