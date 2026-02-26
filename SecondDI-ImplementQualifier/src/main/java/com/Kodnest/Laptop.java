package com.Kodnest;
import org.springframework.stereotype.*;

@Component("lap")
public class Laptop implements ElectronicDevice {
     public void useDevice() {
    	 System.out.println("Laptop is getting used");
     }
}
