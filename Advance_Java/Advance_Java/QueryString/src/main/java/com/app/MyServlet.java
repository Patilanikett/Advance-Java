
package com.app;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/MyServlet")
public class MyServlet extends GenericServlet {

    private static final long serialVersionUID = 1L;

    public MyServlet() {
        System.out.println("Constructor Called");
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
        String ageValue = request.getParameter("txtAge");

        int age = Integer.parseInt(ageValue);

        if (age >= 18) {
            pw.write("Eligible for voting !!! " + name);
        } else {
            pw.write("Not Eligible...! " + name);
        }
    }

    @Override
    public void destroy() {
        super.destroy();
        System.out.println("Destroy Called");
    }
}
