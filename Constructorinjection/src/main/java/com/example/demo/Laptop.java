package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Laptop {
      OS operate;
     
      public Laptop(OS operate) {
    	  this.operate=operate;
      }
      public void build() {
    	  System.out.println("System is building");
    	  operate.operating();
      }
	@Autowired
	  public void setOperate(OS operate) {
		  this.operate = operate;
	  }
     
}
