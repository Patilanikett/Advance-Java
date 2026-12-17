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

@WebServlet("/registrationServlet")
public class RgistrationServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
    public RgistrationServlet() {
        super();
      
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter pw = response.getWriter();
		
		String name = request.getParameter("empName");
		String pass = request.getParameter("empPassword");
		String email = request.getParameter("empEmail");
		String gender = request.getParameter("Gender");
		String age = request.getParameter("AgeGroup");
	
		
		Employee e = new Employee ();
		e.setEmpName(name);
		e.setGender(gender);
		e.setEmpPassword(pass);
		e.setEmpEmail(email);
		e.setAgeGroup(age);
		
		try {
			int i = EmployeeDAO.saveEmployee(e);
			if(i==1) {
				response.sendRedirect("login.html");
			}
			else {
				pw.write("Registration Failed");
				request.getRequestDispatcher("index.html").include(request, response);
			}
			
			
		}
			catch (Exception e2) {
				// TODO: handle exception
				e2.printStackTrace();
			    pw.write("Registration Error: " + e2.getMessage());
			}
	
		
		

	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}