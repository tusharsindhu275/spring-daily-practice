package com.Kodnest;
import org.springframework.stereotype.*;
import org.springframework.beans.factory.annotation.*;

@Component
public class Student {
    
	Laptop ref;
	void study() {
		System.out.println("Student is studying");
	}
	
	void useLaptop() {
		ref.work();
	}

	public Laptop getRef() {
		return ref;
	}
    
	@Autowired
	public void setRef(Laptop ref) {
		this.ref = ref;
	}
	
}
