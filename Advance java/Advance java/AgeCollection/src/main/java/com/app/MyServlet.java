package com.app;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

public class MyServlet extends GenericServlet {

    private static final long serialVersionUID = 1L;

    public MyServlet() {
        System.out.println("Constructor called");
    }

    @Override
    public void init() throws ServletException {
        System.out.println("In init()");
    }

    @Override
    public void service(ServletRequest request, ServletResponse response)
            throws ServletException, IOException {

        System.out.println("In Service");

        response.setContentType("text/html");

        PrintWriter pw = response.getWriter();

        String name = request.getParameter("txtName");
        int age = Integer.parseInt(request.getParameter("txtAge"));

        if (age >= 18) {
            pw.write("Eligible for Voting!!! " + name);
        } else {
            pw.write("Not Eligible for Voting!!");
        }
    }

    @Override
    public void destroy() {
        super.destroy();
        System.out.println("Destroy called");
    }
}