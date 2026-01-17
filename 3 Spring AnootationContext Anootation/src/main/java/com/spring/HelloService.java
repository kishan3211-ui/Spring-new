package com.spring;

import org.springframework.stereotype.Component;

@Component
public class HelloService{
	
	public void displayMessage() {
		
		System.out.println("Thid is annotation example ..");
		
	}
	
}