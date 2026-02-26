package com.Kodnest;
import org.springframework.stereotype.*;
import org.springframework.beans.factory.annotation.*;

@Component
public class Student {
    @Autowired
	Laptop ref;
	void study() {
		System.out.println("Student is studying");
	}
	
	void useLaptop() {
		ref.work();
	}

	
}
