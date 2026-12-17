package com.app.Controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.servlet.http.HttpServletRequest;

public class DemoController {
	@RequestMapping("/")
	public String getLoginForm()
	{
		return "login-form";
	}
	@RequestMapping("/process")
	public String processForm(HttpServletRequest request, Model themodel) {
		String user = request.getParameter("txtUserName");
		user = user.toUpperCase();
		themodel.addAttribute("user",user);
		return "Sucess";
	}

}
