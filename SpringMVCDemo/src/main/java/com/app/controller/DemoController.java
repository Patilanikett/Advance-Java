
package com.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/api")
public class DemoController {

    @GetMapping("/login")
    public String getLoginform() {
        return "Login-form";
    }

    @PostMapping("/process")
    public String processform(
            @RequestParam("studentName") String studentName,
            @RequestParam("password") String password,
            Model theModel) {

        studentName = "Hi " + studentName.toUpperCase();

        theModel.addAttribute("user", studentName);

        return "success";
    }
}
