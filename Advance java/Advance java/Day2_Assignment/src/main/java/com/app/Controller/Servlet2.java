
package com.app.Controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.app.Model.DBConnection;

@WebServlet("/Serv2")
public class Servlet2 extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter pw = response.getWriter();

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("prn") == null) {
            response.sendRedirect("index.html");
            return;
        }

        String prn = (String) session.getAttribute("prn");

        String sql = "SELECT sub1, sub2, sub3, sub4, sub5 "
                   + "FROM student WHERE prn = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                throw new Exception("Database connection failed!");
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, prn);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {

                        pw.println("<html><body>");

                        pw.println("<h2>Student Subject Marks</h2>");

                        pw.println("<p>Subject 1: " + rs.getInt("sub1") + "</p>");
                        pw.println("<p>Subject 2: " + rs.getInt("sub2") + "</p>");
                        pw.println("<p>Subject 3: " + rs.getInt("sub3") + "</p>");
                        pw.println("<p>Subject 4: " + rs.getInt("sub4") + "</p>");
                        pw.println("<p>Subject 5: " + rs.getInt("sub5") + "</p>");

                        pw.println("<br>");

                        pw.println("<form action='Serv4' method='post'>");
                        pw.println("<button type='submit'>Next</button>");
                        pw.println("</form>");

                        pw.println("</body></html>");

                    } else {

                        pw.println("Student not found!");
                    }
                }
            }
        }
        catch (Exception e) {

            pw.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        doGet(request, response);
    }
}
