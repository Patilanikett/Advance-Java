<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"  %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%@ include file="header.html"  %>
Request Headers Details : 
<br><br>
User-Agent : <%= request.getHeader("user.Agent") %>
<br><br>
Locale:<%= request.getLocale() %>
<br><br>
<%@ include file="footer.jsp"  %>
</body>
</html>