package com.app.bean;

import java.io.Serializable;

import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Data
@ToString
@Getter
@Setter
@NoArgsConstructor

public class Student implements Serializable{
	private String fName;
	private String lName;
	private int age;
	
	
	

}
