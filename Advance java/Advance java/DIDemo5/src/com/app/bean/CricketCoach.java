package com.app.bean;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component("cktCoach")
@Lazy
public class CricketCoach implements Coach{
	
	@Autowired
	@Qualifier("happyFortuneService")
	FortuneService fortuneService;

	@Override
	public String getDailyWorkout() {
		// TODO Auto-generated method stub
		System.out.println("In the DailyWorkout");
		return null;
	}

	@Override
	public String getDailyFortune() {
		// TODO Auto-generated method stub
		System.out.println("In the DailyFortune");
		return null;
	}

}
