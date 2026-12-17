<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<%
	String unm = request.getParameter("txtUserName");
	String pwd = request.getParameter("txtUserName");
	if(unm.equals("admin")&&pwd.equals("admin123")){
		out.write("login Succesfull");
	}else{
		out.write("Invalid user or password");
	}
%>

<%-- <%
	user details:
		userName:${param.txtUserName}
<br>
password:${param.txtPassword}
%> --%>

</body>
</html>