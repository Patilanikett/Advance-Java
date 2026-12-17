package com.app.bean;

import org.springframework.beans.factory.annotation.Value;

public class Student {
	
//	@Value("sayalee")
	private String name;
	private String hobby;
	private String interestedCourse;
	public Student() {
		super();
	}
	public Student(String name, String hobby, String interestedCourse) {
		super();
		this.name = name;
		this.hobby = hobby;
		this.interestedCourse = interestedCourse;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getHobby() {
		return hobby;
	}
//	@Value("Reading")
	public void setHobby(String hobby) {
		this.hobby = hobby;
	}
	public String getInterestedCourse() {
		return interestedCourse;
	}
	public void setInterestedCourse(String interestedCourse) {
		this.interestedCourse = interestedCourse;
	}
	@Override
	public String toString() {
		return "Student [name=" + name + ", hobby=" + hobby + ", interestedCourse=" + interestedCourse + "]";
	}
	
	
	

}
