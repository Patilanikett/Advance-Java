<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"
	import="com.app.dao.EmployeeDAO,java.util.*,com.app.bean.Employee"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<%@ taglib prefix="c" uri="jakarta.tags.core"%>
	<%
	List<Employee> list = EmployeeDAO.getAllEmployees();
	pageContext.setAttribute("list", list);
	%>
	<table border="1">
		<tr>
			<th>Id</th>
			<th>Name</th>
			<th>Password</th>
			<th>Email</th>
			<th>Gender</th>
			<th>AgeGroup</th>
			<th>Edit</th>
			<th>Delete</th>
		</tr>

		<c:forEach var="temp" items="${list}">
			<tr>
				<td>${temp.empId}</td>
				<td>${temp.empName}</td>
				<td>${temp.empPass}</td>
				<td>${temp.empEmail}</td>
				<td>${temp.gender}</td>
				<td>${temp.ageGroup}</td>
				<td>
				
				<a href="editEmployee.jsp?id=${temp.empId}">Edit</a>
				
				</td>
				<td><a href="deleteEmployee.jsp?id=${temp.empId}">Delete</a></td>
			</tr>
		</c:forEach>
	</table>
</body>
</html>