package com.app;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

public class Servlet1 extends HttpServlet {
	private static final long serialVersionUID = 1L;

    /**
     * Default constructor. 
     */
    public Servlet1() {
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */

protected void doGet(HttpServletRequest request,
                     HttpServletResponse response)
                     throws ServletException, IOException {

    response.setContentType("text/html");

    PrintWriter pw = response.getWriter();

    String pwd = (String) request.getAttribute("pass");

    pw.write("UserName: " + request.getParameter("txtUserName"));
    pw.write("<br>Password: " + request.getParameter("txtPass"));
    pw.write("<br>Pass after Filter: " + pwd);

    if (pwd != null && pwd.equalsIgnoreCase("ROOT123")) {
        pw.write("<br>Login Successful!");
    } else {
        pw.write("<br>Login Failed!");
    }
}


	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
