<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
String unm = request.getParameter("txtUserName");
String pwd = request.getParameter("txtPass");
if(unm.equals("admin")&&pwd.equals("admin123"));
%>
UserDetails:
UserName : ${param.txtUserName}
<br>
Password : ${param.txtPassword}
</body>
</html>