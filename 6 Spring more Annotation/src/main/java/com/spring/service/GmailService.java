package com.spring.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
@Lazy
@Primary
public class GmailService implements EmailService{
	
	
	@Value("${app.gmailEmail}")
	public String gmailEmail;
	
	
	public  GmailService() {
		
		System.out.println("This is a GmailService Message");
		
		
	}
	

	@Override
	public void printEmailService(String Message) {
		// TODO Auto-generated method stub
		
		System.out.println("Hello Gmail User , You recive this message "+Message+ "From  this email id :-"+gmailEmail);
		
	}
	
	
	
	
}