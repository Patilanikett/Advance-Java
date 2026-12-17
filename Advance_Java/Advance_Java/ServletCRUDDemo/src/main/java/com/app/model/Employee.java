package com.app.model;

public class Employee {
	private int empId;
	private String empName;
	private String empPassword;
	private String empEmail;
	private String gender;
	private String ageGroup;
	public Employee(String empName, String empPassword, String empEmail, String gender, String ageGroup) {
		super();
		this.empName = empName;
		this.empPassword = empPassword;
		this.empEmail = empEmail;
		this.gender = gender;
		this.ageGroup = ageGroup;
	}
	
	public Employee() {
		
	}

}
