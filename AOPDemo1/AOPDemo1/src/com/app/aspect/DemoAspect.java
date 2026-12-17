package com.app.aspect;

import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class DemoAspect {

	@Before("execution(public *com.app.dao.*.add*())")
	public void beforeAdvice()
	{
		System.out.println("Before Advice Called!!");
	}
	@After("forDAOPackage()")
	public void afterAdvice()
	{
		System.out.println("After Advice Called");
	}
}
