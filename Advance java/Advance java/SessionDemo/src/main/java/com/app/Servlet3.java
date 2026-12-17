
package com.app;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/Serv3")
public class Servlet3 extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter pw = response.getWriter();

        HttpSession session = request.getSession(false);

        if (session != null) {

            session.invalidate();

            pw.println("<h2>Logout Successful!</h2>");

        } else {

            pw.println("<h2>You are already logged out!</h2>");
        }

        pw.println("<a href='login.html'>Login Again</a>");
    }

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        doGet(request, response);
    }
}
