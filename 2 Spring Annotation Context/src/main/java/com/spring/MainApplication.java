package com.spring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainApplication{
	
	public static void main(String args[]) {
		
		ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
			
			
			HelloService helloObj = context.getBean(HelloService.class);
			
			helloObj.getHelloServiceMessage();
			
		
			
		DemoService demoObj  = 	context.getBean(DemoService.class);
		demoObj.printDemoMessage();
		System.out.println("2 message :"+demoObj.getDemoMessage());
		
	}
	
}

/*

main() method starts
      ↓
Spring loads beans.xml
      ↓
Beans are created by Spring
      ↓
Beans are fetched using getBean()
      ↓
Methods are called on beans



*/