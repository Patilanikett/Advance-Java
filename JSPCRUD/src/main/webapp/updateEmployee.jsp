
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<%@ page import="com.app.dao.EmployeeDAO" %>
<%@ page import="com.app.bean.Employee" %>

<jsp:useBean id="e" class="com.app.bean.Employee" />

<jsp:setProperty property="*" name="e" />

<%
    try {
        boolean ans = EmployeeDAO.updateEmployee(e);

        if (ans) {
            response.sendRedirect("viewEmployee.jsp");
        } else {
            out.println("Employee Update Failed!");
        }

    } catch (Exception ex) {
        out.println("Error: " + ex.getMessage());
    }
%>
