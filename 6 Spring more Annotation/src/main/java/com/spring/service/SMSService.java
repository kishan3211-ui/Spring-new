package com.spring.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Service
@Scope("singleton")
public class SMSService{
	
	@Value("${app.number}")
	String number;
	
	public SMSService() {
		
		System.out.println("its is a SMSService Invoked...!");
		
	}
	
	public void printSMSService(String Message) {
		
		System.out.println("Its recive test sms :"+Message+"from this sender :-"+number);
		
	}
	
	@PostConstruct
	
	public void init() {
		
		System.out.println("sms recived initilized");
		
		//Use @PostConstruct for any initialization logic that requires those injected values.
		
	}
	
	@PreDestroy
	
	public void destroy() {
		
		System.out.println("sms service destroy");
		
	}
	
}