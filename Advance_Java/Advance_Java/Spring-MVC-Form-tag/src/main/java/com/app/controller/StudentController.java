package com.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import com.app.entity.Student;

@Controller
@RequestMapping("/Student")
public class StudentController {
	@RequestMapping("ShowForm")
	public String ShowFrom(Model theModel)
	{
		Student student = new Student();
		theModel.addAttribute("theStudent",student);
		return "Student-form";
	}
	@RequestMapping("/Process")
	public String ProcessForm(@ModelAttribute("theStudent")Student theStudent)
	{
		System.out.println(theStudent);
		return "Student-Conformation";
	}
	

}
