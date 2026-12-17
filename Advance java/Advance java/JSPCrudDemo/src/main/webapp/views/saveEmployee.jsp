
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="com.app.bean.Employee" %>
<%@ page import="com.app.dao.EmployeeDAO" %>

<%
    String name = request.getParameter("empName");
    String password = request.getParameter("empPassword");
    String email = request.getParameter("empEmail");
    String ageGroup = request.getParameter("ageGroup");
    String gender = request.getParameter("gender");

    if (name == null || password == null || email == null
            || ageGroup == null || gender == null ) {

        out.println("<h3>Please fill all fields and accept terms.</h3>");
        out.println("<a href='index.html'>Go Back</a>");

    } else {

        Employee emp = new Employee();

        emp.setEmpName(name);
        emp.setEmpPassword(password);
        emp.setEmpEmail(email);
        emp.setAgeGroup(ageGroup);
        emp.setGender(gender);

        try {

            int result = EmployeeDAO.saveEmployee(emp);

            if (result > 0) {

                response.sendRedirect("viewEmployee.jsp");

            } else {

                out.println("<h3>Employee Not Saved!</h3>");
                out.println("<a href='index.html'>Try Again</a>");
            }

        } catch (Exception e) {

            application.log("Employee registration failed", e);

            out.println("<h3>Database Error: Employee Not Saved!</h3>");
            out.println("<p>" + e.getMessage() + "</p>");
            out.println("<a href='index.html'>Go Back</a>");
        }
    }
%>
