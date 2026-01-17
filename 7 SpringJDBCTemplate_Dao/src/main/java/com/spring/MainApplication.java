package com.spring;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.spring.config.AppConfig;
import com.spring.dao.UserDao;
import com.spring.model.User;

public class MainApplication{
	
	
	public static void main(String args[]) {
		
		
		try {
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
		
	UserDao userDao = 	context.getBean(UserDao.class);
	
	userDao.addUser(new User("Messi", "messi@gmail.com"));
	
	}catch(Exception e) {
		
		
		System.out.println("Exception :"+e);
		
	}
		
	}
	
}