package com.app.bean;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
//@Lazy
@Primary
@Scope("prototype")
public class BadmintonCoach implements Coach{
	
	@Autowired
	@Qualifier("sadFortuneService")
	FortuneService fortuneService;

	
	
	public BadmintonCoach() {
		super();
		System.out.println("In Default of BadmintonCoach");
	}

	@Override
	public String getDailyWorkout() {
		// TODO Auto-generated method stub
		System.out.println("In getDailyWorkout of BadmintonCoach");
		return null;
	}

	@Override
	public String getDailyFortune() {
		// TODO Auto-generated method stub
		System.out.println("In getDailyFortune of BadmintonCoach");
		return null;
	}

}
