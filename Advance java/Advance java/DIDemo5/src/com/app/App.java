package com.app;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.app.bean.BadmintonCoach;
import com.app.bean.Coach;
import com.app.bean.CricketCoach;


public class App {
	public static void main(String[] args) {
		
//		ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
		Coach coach1 = context.getBean(CricketCoach.class);
		Coach coach2 = context.getBean(BadmintonCoach.class);
		
//		System.out.println(coach1.getDailyWorkout());
//		System.out.println(coach1.getDailyFortune());
		
		if(coach1 == coach2 ) {
			System.out.println("same");
			
		}
		else {
			System.out.println("Different");
		}
		
	}

}
