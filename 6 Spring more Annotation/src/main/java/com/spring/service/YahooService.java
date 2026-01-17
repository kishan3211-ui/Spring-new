package com.spring.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class YahooService implements EmailService{

	@Value("${app.yahooEmail}")
	
	public String yahooEmail;
	
	public YahooService() {
		
		System.out.println("Yahoo service invoked...!");
		
	}
	
	
	
	@Override
	public void printEmailService(String Message) {
		// TODO Auto-generated method stub
		System.out.println("Hello yahoo user, You recive this message :-"+Message+"from this yahoo email :"+yahooEmail);
		
	}
	
	
	
}