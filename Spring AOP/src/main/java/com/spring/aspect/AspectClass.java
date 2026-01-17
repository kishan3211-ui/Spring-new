package com.spring.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class AspectClass{
	
	@Pointcut("execution (* com.spring.service.*.*(..))")
	public void Service() {}
	
	@Before("Service")
	
	public void runsBefore() {
		
		
		System.out.println("Runs Before");	
	}
	
	@After("Service()")
	
	public void runsAfter() {
		
		System.out.println("Runs After");		
	}
	
	@AfterReturning("Service()")
	
	public void runsAfterReturning() {
		
		System.out.println("Runs After Returning");		
	}
	
	
	@AfterThrowing("Service()")
	
	public void runAfterThrowing() {
		
		System.out.println("Runs After Throwing");		
	}
	

	@Around("service()")
	public void aroundMethod(ProceedingJoinPoint pjp) throws Throwable{
		System.out.println("Before Proceeding");
			pjp.proceed();
		System.out.println("After Proceeding");
	}
	
	
	
}