package com.app.Controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

import com.app.DAO.EmployeeDAO;
import com.app.Model.Employee;


@WebServlet("/loginServlet")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   
    public LoginServlet() {
        super();
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		
		response.setContentType("Text/html");
		PrintWriter pw = response.getWriter();
		
		String name = request.getParameter("empName");
		String pass = request.getParameter("empPassword");
		
		Employee e = new Employee ();
		e.setEmpName(name);
		e.setEmpPassword(pass);
		
		try {
			boolean status = EmployeeDAO.validate(e);
			if(status) {
				pw.write("Login Scuccessfull");
				request.getRequestDispatcher("login.html").include(request, response);
			}
			else {
				pw.write("Login unsuccessfull");
				request.getRequestDispatcher("login.html").include(request, response);
			}
		} catch (Exception e2) {
			
		}
		}
		
		
		
		
	

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		doGet(request, response);
	}

}