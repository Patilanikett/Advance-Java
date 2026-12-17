<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"
	import="com.app.dao.EmployeeDAO,com.app.bean.Employee" errorPage="error.jsp"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<%
	int id = Integer.parseInt(request.getParameter("id"));
	Employee e = EmployeeDAO.getEmployeeById(id);
	%>
	<h1>Edit Form</h1>
	<form action="editEmp.jsp" method="post">
		<table border="1">
			<tr>
				<input hidden="hidden" name="empId" value="<%=e.getEmpId()%>">
			</tr>
			<tr>
				<td>Enter Employee Name :</td>
				<td><input type="text" name="empName"
					value="<%=e.getEmpName()%>"></td>
			</tr>
			<tr>
				<td>Enter Employee Password :</td>
				<td><input type="password" name="empPass"
					value="<%=e.getEmpPass()%>"></td>
			</tr>
			<tr>
				<td>Enter Employee Email :</td>
				<td><input type="email" name="empEmail"
					value="<%=e.getEmpEmail()%>"></td>
			</tr>


			<tr>
				<td>Select Gender :</td>
				<td>
					<%
					if (e.getGender().equals("male")) {
					%>
					 <input type="radio" name="gender" value="Male" CHECKED>Male
					<input type="radio" name="gender" value="Female">Female 
					<%
 }
 %>
					<%
					if (e.getGender().equals("female")) {
					%>
                   <input type="radio" name="gender" value="Male">Male
                    <input type="radio" name="gender" value="Female" CHECKED>Female 
					<%
 }
 %>
				</td>
			</tr>

			<tr>
				<td>Select Age Group :</td>
				<td><select name="ageGroup">
						<%
						if (e.getAgeGroup().equals("18-20")) {
						%>

						<option Selected="selected">18-20</option>
						<%
						} else {
						%>
						<option value="18-20">18-20</option>
						<%
						}
						%>

						<%
						if (e.getAgeGroup().equals("21-25")) {
						%>

						<option Selected="selected">21-25</option>
						<%
						} else {
						%>
						<option value="21-25">21-25</option>
						<%
						}
						%>

						<%
						if (e.getAgeGroup().equals("26-30")) {
						%>

						<option Selected="selected">26-30</option>
						<%
						} else {
						%>
						<option value="26-30">26-30</option>
						<%
						}
						%>

						<%
						if (e.getAgeGroup().equals("31-35")) {
						%>

						<option Selected="selected">31-35</option>
						<%
						} else {
						%>
						<option value="31-35">31-35</option>
						<%
						}
						%>

				</select></td></tr>
			<tr>
				<td><input type="checkbox" name="terms"></td>
				<td>Agree terms and conditions!!</td>
			</tr>

			<tr>
				<td></td>
				<td><input type="submit" value="Edit"></td>
			</tr>










		</table>

	</form>
</body>
</html>