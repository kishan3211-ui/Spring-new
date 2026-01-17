package com.spring;


public class EmailService{

	private String emailMessage;

	public EmailService(String emaiMessage) {
		super();
		this.emailMessage = emaiMessage;
	}

	
	
	public void printEmailMessage() {
		
		System.out.println("This is first email message :"+emailMessage);
		
	}
	
	
	
}