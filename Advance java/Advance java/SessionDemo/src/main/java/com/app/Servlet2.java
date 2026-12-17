
package com.app;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/Serv2")
public class Servlet2 extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter pw = response.getWriter();

        HttpSession session = request.getSession(false);

        if (session != null && session.getAttribute("nm") != null) {

            request.getRequestDispatcher("link.html")
                   .include(request, response);

            pw.println("<h2>Profile Details</h2>");

            pw.println("Session ID: " + session.getId());

            pw.println("<br>Creation Time: "
                    + session.getCreationTime());

            pw.println("<br>User Name: "
                    + session.getAttribute("nm"));

        } else {

            response.sendRedirect("login.html");
        }
    }

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        doGet(request, response);
    }
}
