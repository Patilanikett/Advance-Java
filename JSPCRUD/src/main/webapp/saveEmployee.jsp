
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<%@ page import="com.app.dao.EmployeeDAO" %>
<%@ page import="com.app.bean.Employee" %>

<jsp:useBean id="emp" class="com.app.bean.Employee"
    scope="request" />

<jsp:setProperty property="*" name="emp" />

<%
    try {
        int i = EmployeeDAO.saveEmployee(emp);

        if (i > 0) {
            response.sendRedirect("viewEmployee.jsp");
        } else {
            out.println("Employee Not Saved");
        }

    } catch (Exception ex) {
        out.println("Error: " + ex.getMessage());
    }
%>
