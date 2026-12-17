
package com.app;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/Serv1")
public class Servlet1 extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter pw = response.getWriter();

        String name = request.getParameter("empName");
        String pass = request.getParameter("empPassword");

        if ("admin".equals(name) && "admin123".equals(pass)) {

            HttpSession session = request.getSession();

            session.setAttribute("nm", name);

            pw.println("<h2>Login Successful!</h2>");

            request.getRequestDispatcher("link.html")
                   .include(request, response);

        } else {

            pw.println("<h2>Login Unsuccessful!</h2>");

            request.getRequestDispatcher("login.html")
                   .include(request, response);
        }
    }

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.sendRedirect("login.html");
    }
}
