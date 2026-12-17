package com.app.bean;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class HappyFortuneService implements FortuneService{
	
	public HappyFortuneService() {
		System.out.println("In Default HappyFortuneService");
	}

	@Override
	public String getFortune() {
		// TODO Auto-generated method stub
		return "Today is Your Lucky Day";
	}

}
