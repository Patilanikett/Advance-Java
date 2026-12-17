
package com.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.app.entity.Customer;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/customer")
public class CustomerController {

    @GetMapping("/showForm")
    public String getform(Model theModel) {

        Customer theCustomer = new Customer();

        theModel.addAttribute("theCustomer", theCustomer);

        return "customer-form";
    }

    @PostMapping("/process")
    public String processForm(
            @Valid @ModelAttribute("theCustomer") Customer theCustomer,
            BindingResult theBindingResult) {

        if (theBindingResult.hasErrors()) {
            return "customer-form";
        }

        return "Customer-Confirmation";
    }
}
