package com.app.Model;

public class Employee {
	
	private int empId;
	private String empName;
	private String empPassword;
	private String empEmail;
	private String gender;
	private String ageGroup;
	
	public Employee() {
		
	}
	
	public Employee( String empName, String empPassword, String empEmail, String gender, String ageGroup) {
		
		this.empName = empName;
		this.empPassword = empPassword;
		this.empEmail = empEmail;
		this.gender = gender;
		this.ageGroup = ageGroup;
	}

	@Override
	public String toString() {
		return "Employee [empName=" + empName + ", empPassword=" + empPassword + ", empEmail=" + empEmail + ", gender="
				+ gender + ", ageGroup=" + ageGroup + "]";
	}

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	public String getEmpPassword() {
		return empPassword;
	}

	public void setEmpPassword(String empPassword) {
		this.empPassword = empPassword;
	}

	public String getEmpEmail() {
		return empEmail;
	}

	public void setEmpEmail(String empEmail) {
		this.empEmail = empEmail;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getAgeGroup() {
		return ageGroup;
	}

	public void setAgeGroup(String ageGroup) {
		this.ageGroup = ageGroup;
	}
	
	
	

}
