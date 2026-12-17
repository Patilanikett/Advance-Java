package com.app.bean;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class SadFortuneService implements FortuneService {

	public SadFortuneService() {
		System.out.println("In Default SadFortuneService");
	}

	@Override
	public String getFortune() {
		// TODO Auto-generated method stub
		return "UnLucky Day";
	}

}
