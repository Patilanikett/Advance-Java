<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" errorPage ="error.jsp"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
int a = Integer.parseInt(request.getParameter("txtNum1"));
int b = Integer.parseInt(request.getParameter("txtNum2"));
int c = a/b;

out.write("c = "+c);
%>
</body>
</html>