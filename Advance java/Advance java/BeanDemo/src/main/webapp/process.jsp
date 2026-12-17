<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
	<jsp:useBean id="s" class="com.app.bean.Student"></jsp:useBean>
	
	<jsp:setProperty property="*" name="s"/>
	Student Details:
	<hr>
	Student First Name : <jsp:getProperty property="fName" name="s"/>
	<br><br>
	Student Last Name : <jsp:getProperty property="lName" name="s"/>
	<br><br>
	Student Age : <jsp:getProperty property="age" name="s"/>
	<br><br>
</body>
</html>