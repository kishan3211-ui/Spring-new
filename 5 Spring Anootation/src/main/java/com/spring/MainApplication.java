package com.spring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApplication{
	
	
	public static void main(String[] args) {
	
	
		ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
		
		UserService userObj = context.getBean(UserService.class);
		userObj.actionPerformed();
	
	
	}
	
}