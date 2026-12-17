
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

@WebServlet("/Serv4")
public class Servlet4 extends HttpServlet {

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

        String sql = "SELECT s.*, r.total, r.average, r.result "
                   + "FROM student s "
                   + "JOIN student_result r ON s.prn = r.prn "
                   + "WHERE s.prn = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                throw new Exception("Database connection failed!");
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, prn);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {

                        pw.println("<html><body>");

                        pw.println("<h2>University Final Result</h2>");

                        pw.println("<h3>Student Details</h3>");

                        pw.println("PRN: " + rs.getString("prn") + "<br>");
                        pw.println("Name: " + rs.getString("name") + "<br><br>");

                        pw.println("<h3>All Subject Marks</h3>");

                        pw.println("Subject 1: " + rs.getInt("sub1") + "<br>");
                        pw.println("Subject 2: " + rs.getInt("sub2") + "<br>");
                        pw.println("Subject 3: " + rs.getInt("sub3") + "<br>");
                        pw.println("Subject 4: " + rs.getInt("sub4") + "<br>");
                        pw.println("Subject 5: " + rs.getInt("sub5") + "<br>");

                        pw.println("<hr>");

                        pw.println("<h3>Total Marks: " + rs.getInt("total") + "</h3>");

                        pw.println("<h3>Average: " + rs.getDouble("average") + "</h3>");

                        pw.println("<h2>Final Result: " + rs.getString("result") + "</h2>");

                        pw.println("<br><a href='Serv3'>Logout</a>");

                        pw.println("</body></html>");

                    } else {

                        pw.println("Result not found!");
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
