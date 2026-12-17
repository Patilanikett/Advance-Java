
<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<%@ page import="com.app.dao.EmployeeDAO" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Update Employee</title>
</head>
<body>
<jsp:useBean id="e" class="com.app.bean.Employee" />
<jsp:setProperty property="*" name="e" />
<%
        boolean ans = EmployeeDAO.updateEmployee(e);
        if (ans) {
            response.sendRedirect("viewEmployee.jsp");
            return;
        } else {
            out.println("Employee Not Updated!");

        }
%>
<br><br>
<a href="viewEmployee.jsp">Back to Employee List</a>
</body>
</html>
