package com.spring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class UserService{
	
	
	private HelloService helloService;
	private EmailService emailService;
	
	//field injection
	@Autowired
	private SMSService smsService;
	
	public UserService() {
		
		System.out.	println("This is a UserService method");	
		
	}

	
	//constructor injection
	
		@Autowired
	public UserService(EmailService emailService) {
		
		this.emailService = emailService;
	}


	

		//Setter injection
		@Autowired

		public void setHelloService(HelloService helloService) {
			this.helloService = helloService;
		}
	
		
		
		public void actionPerformed() {
			
			smsService.printSMSService();
			helloService.printHelloService();
			emailService.printEmailMessage();
			
		}
		
	
		
	
	
	
	
	
}