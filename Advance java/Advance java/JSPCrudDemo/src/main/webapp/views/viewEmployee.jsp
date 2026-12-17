<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<%@ page import="com.app.dao.EmployeeDAO" %>
<%@ page import="com.app.bean.Employee" %>
<%@ page import="java.util.List" %>

<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>View Employee</title>
</head>
<body>

<h2>Employee List</h2>

<%-- <% List<Employee> list = EmployeeDAO.getAllEmployee(); 
	pageContext.setAttribute("list",list);	
	%> --%>

<%
    try {
        List<Employee> list = EmployeeDAO.getAllEmployee();

        pageContext.setAttribute("list", list);

    } catch (Exception ex) {
        application.log("Error while fetching employees", ex);
        out.println("Unable to fetch employee records.");
        return;
    }
%>

<table border="1">

    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Password</th>
        <th>Email</th>
        <th>Gender</th>
        <th>Age Group</th>
        <th>Edit</th>
        <th>Delete</th>
    </tr>

    <c:forEach var="temp" items="${list}">

        <tr>

            <td>${temp.empId}</td>
            <td>${temp.empName}</td>
            <td>${temp.empPassword}</td>
            <td>${temp.empEmail}</td>
            <td>${temp.gender}</td>
            <td>${temp.ageGroup}</td>

            <td>
                <a href="editEmployee.jsp?id=${temp.empId}">
                    Edit
                </a>
            </td>

            <td>
                <a href="deleteEmployee.jsp?id=${temp.empId}">
                    Delete
                </a>
            </td>

        </tr>

    </c:forEach>

</table>

<br>

<a href="../index.jsp">Home</a>

</body>
</html>