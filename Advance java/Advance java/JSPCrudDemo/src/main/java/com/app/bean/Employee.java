package com.app.bean;

import java.io.Serializable;

import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@Getter
@Setter
@NoArgsConstructor
public class Employee implements Serializable{
	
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
	
	
	
	
}
