
package com.app;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/MyServlet")

public class MyServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter pw = response.getWriter();

        // Get Student Details

        String name = request.getParameter("txtStudentName");

        String pass = request.getParameter("txtStudentPass");

        // Login Validation

        if ("admin".equals(name) && "admin123".equals(pass)) {

            pw.println("<html><body>");

            pw.println("<h1>Login Successful!</h1>");

            pw.println("<h2>Welcome " + name + "</h2>");

            pw.println("</body></html>");

        } else {

            pw.println("<html><body>");

            pw.println("<h1>Invalid Name or Password!</h1>");

            pw.println("</body></html>");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.sendRedirect("login.html");
    }
}
