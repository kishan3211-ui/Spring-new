package com.spring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.stereotype.Component;

import com.spring.service.EmailService;
import com.spring.service.HelloService;
import com.spring.service.SMSService;

@Component
public class MainApplication{
	
	private EmailService emailService;
	private SMSService smsService;
	
	@Autowired
	
	private HelloService helloService;

	

	@Autowired
	public MainApplication(EmailService emailService) {
		
		this.emailService = emailService;
	}



	@Autowired



	public void setSmsService(SMSService smsService) {
		this.smsService = smsService;
	}
	
	
	public void actionPerformed() {
		
		helloService.printHelloService();
		emailService.printEmailService("How are you ?");
		smsService.printSMSService("How are you  ?");
		
	}
	
	
	public static void main(String[] args) {
		
		ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
		
		MainApplication app = context.getBean(MainApplication.class);
		app.actionPerformed();
		
		
		SMSService sms1 = context.getBean(SMSService.class);
		System.out.print("SMS 1 :"+sms1);
		sms1.printSMSService("First SMS");
		
		
		
		SMSService sms2 = context.getBean(SMSService.class);
		System.out.println("SMS2 :"+sms2);
		sms2.printSMSService("Second SMS ");
		
		

		((AbstractApplicationContext) context).close();
		
	}
	
	
	
	
	
}