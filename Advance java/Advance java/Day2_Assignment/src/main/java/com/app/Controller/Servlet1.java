
package com.app.Controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import com.app.Model.DBConnection;

@WebServlet("/Serv1")

public class Servlet1 extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        response.sendRedirect(request.getContextPath() + "/index.html");
    }

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        String prn = request.getParameter("prn");
        String name = request.getParameter("name");

        Connection con = null;

        try {

            int m1 = Integer.parseInt(request.getParameter("sub1"));
            int m2 = Integer.parseInt(request.getParameter("sub2"));
            int m3 = Integer.parseInt(request.getParameter("sub3"));
            int m4 = Integer.parseInt(request.getParameter("sub4"));
            int m5 = Integer.parseInt(request.getParameter("sub5"));

            // Marks validation
            if (m1 < 0 || m1 > 100 ||
                m2 < 0 || m2 > 100 ||
                m3 < 0 || m3 > 100 ||
                m4 < 0 || m4 > 100 ||
                m5 < 0 || m5 > 100) {

                response.getWriter().println("Invalid Marks!");
                return;
            }

            // Calculate total and average
            int total = m1 + m2 + m3 + m4 + m5;

            double avg = total / 5.0;

            // Check result
            String result;

            if (m1 >= 40 && m2 >= 40 && m3 >= 40 &&
                m4 >= 40 && m5 >= 40) {

                result = "PASS";

            } else {

                result = "FAIL";
            }

            // Database connection
            con = DBConnection.getConnection();

            if (con == null) {
                throw new Exception("Database connection failed!");
            }

            con.setAutoCommit(false);

            // Insert student details
            String sql1 = "INSERT INTO student "
                    + "(prn, name, sub1, sub2, sub3, sub4, sub5) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?)";

            try (PreparedStatement ps1 = con.prepareStatement(sql1)) {

                ps1.setString(1, prn);
                ps1.setString(2, name);
                ps1.setInt(3, m1);
                ps1.setInt(4, m2);
                ps1.setInt(5, m3);
                ps1.setInt(6, m4);
                ps1.setInt(7, m5);

                ps1.executeUpdate();
            }

            // Insert result details
            String sql2 = "INSERT INTO student_result "
                    + "(prn, total, average, result) "
                    + "VALUES (?, ?, ?, ?)";

            try (PreparedStatement ps2 = con.prepareStatement(sql2)) {

                ps2.setString(1, prn);
                ps2.setInt(2, total);
                ps2.setDouble(3, avg);
                ps2.setString(4, result);

                ps2.executeUpdate();
            }

            // Commit transaction
            con.commit();

            // Create session
            HttpSession session = request.getSession();

            session.setAttribute("prn", prn);

            // Redirect to second page
            response.sendRedirect(request.getContextPath() + "/Serv2");

        }

        catch (Exception e) {

            try {

                if (con != null) {
                    con.rollback();
                }

            }
            catch (Exception ex) {
                ex.printStackTrace();
            }

            response.getWriter().println("Error: " + e.getMessage());

            e.printStackTrace();
        }

        finally {

            try {

                if (con != null) {
                    con.setAutoCommit(true);
                    con.close();
                }

            }
            catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
