package com.Kodnest;

import org.springframework.stereotype.*;
@Component("mob")
public class Mobile implements ElectronicDevice {
    public void useDevice() {
    	System.out.println("Mobile is getting used");
    }
}
