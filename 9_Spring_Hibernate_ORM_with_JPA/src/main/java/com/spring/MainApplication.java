package com.spring;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.spring.dbConfig.HibernateConfig;
import com.spring.model.User;
import com.spring.service.UserService;

public class MainApplication{
	
	public static void main(String args[]) {
		
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(HibernateConfig.class);
		
		UserService userService = context.getBean(UserService.class);
		
		try {
			
			
			User user = new User("Balck Devil", "devil@gmail.com", "Devil@123");
			userService.add(user);
			
			
			
		}catch(Exception e) {
			
			System.out.println("Exception "+e);
			
		}
	}
	
}