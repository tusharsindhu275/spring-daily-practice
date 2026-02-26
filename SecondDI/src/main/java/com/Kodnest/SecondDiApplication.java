package com.Kodnest;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SecondDiApplication {

	public static void main(String[] args) {
	ApplicationContext ac =	SpringApplication.run(SecondDiApplication.class, args);
	Student st = ac.getBean(Student.class);
	st.study();
	st.useLaptop();
	}

}
