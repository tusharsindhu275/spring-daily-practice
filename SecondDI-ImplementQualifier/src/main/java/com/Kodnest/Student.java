package com.Kodnest;
import org.springframework.stereotype.*;
import org.springframework.beans.factory.annotation.*;

@Component
public class Student {
    
	ElectronicDevice ref;
	void study() {
		System.out.println("Student is studying");
	}
	void workingWithDevice() {
		ref.useDevice();
	}
	public Student(@Qualifier("lap") ElectronicDevice ref) {
		super();
		this.ref = ref;
	}
	
	

	
}
