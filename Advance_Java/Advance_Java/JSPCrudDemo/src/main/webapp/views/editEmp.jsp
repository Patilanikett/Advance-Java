<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="com.app.dao.EmployeeDAO" errorPage="error.jsp"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<jsp:useBean id="e" class="com.app.bean.Employee"/>
<jsp:setProperty property="*" name="e"/>
<%
boolean ans = EmployeeDAO.updateEmployee(e);
if(ans){
	response.sendRedirect("viewEmployee.jsp");
}
%>
</body>
</html>