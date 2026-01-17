package com.spring.service;

import org.springframework.stereotype.Service;

@Service
public class AppService{
	
	public void addService() {
		
		System.out.println("user_Service add Called");
		
	}
	
	public void viewService() {
		
		System.out.println("user_Service view called");
		
	}
	
	public void errorService() {
		
		throw new RuntimeException("user service error provide");
		
	}
	
}