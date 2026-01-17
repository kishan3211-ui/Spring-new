package com.spring;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApplication{
	
	public static void main(String args[]) {
		
		
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
		
		DemoService demoObj = context.getBean(DemoService.class);
		demoObj.printService();
		
		
		HelloService helloObj = context.getBean(HelloService.class);
		helloObj.displayMessage();
		
		
		
	}
	
}