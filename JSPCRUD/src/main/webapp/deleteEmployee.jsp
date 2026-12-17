
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<%@ page import="com.app.dao.EmployeeDAO" %>

<%
    try {
        int id = Integer.parseInt(request.getParameter("id"));

        boolean ans = EmployeeDAO.deleteEmployee(id);

        if (ans) {
            response.sendRedirect("viewEmployee.jsp");
        } else {
            out.println("Employee Deletion Failed!");
        }

    } catch (Exception ex) {
        out.println("Error: " + ex.getMessage());
    }
%>
