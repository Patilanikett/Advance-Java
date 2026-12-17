
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Forward Page</title>
</head>
<body>

<jsp:forward page="second.jsp">
    <jsp:param value="India" name="Country"/>
</jsp:forward>

</body>
</html>
