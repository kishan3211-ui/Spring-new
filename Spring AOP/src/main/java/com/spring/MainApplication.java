package com.spring;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.spring.config.AppConfig;
import com.spring.service.AppService;

public class MainApplication{
	
	public static void main(String args[]) {
		
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
		
		AppService service = context.getBean(AppService.class);
		
		service.addService();
		service.viewService();
		
		try {
			
			service.errorService();
			
			
		}catch(Exception e) {
			
			System.out.println("Exception :"+e);
			
		}
		
	}
	
}