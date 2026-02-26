package com.Kodnest;
import org.springframework.stereotype.*;

@Component
public class Student {
   
	Laptop ref;
	void study() {
		System.out.println("Student is studying");
	}
	void useLaptop() {
		ref.work();
	}
	public Student(Laptop ref) {
		super();
		this.ref = ref;
	}
	
}
