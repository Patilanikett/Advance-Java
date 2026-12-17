
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.app.dao.EmployeeDAO" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Delete Employee</title>
</head>
<body>
<center>
<%
        String idValue = request.getParameter("id");
        if (idValue == null || idValue.trim().isEmpty()) {
            out.println("Employee ID is missing!");
            return;
        }
        int id = Integer.parseInt(idValue);
        // Call existing DAO delete method
        boolean ans = EmployeeDAO.deleteEmployee(id);
        if (ans) {
            out.println("Employee Deleted Successfully!");
        } else {
            out.println("Employee Not Found or Not Deleted!");
        }
%>
<br><br>
<a href="viewEmployee.jsp">Back to Employee List</a>
</center>
</body>
</html>
