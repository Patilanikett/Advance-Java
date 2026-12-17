
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Registration Successful</title>
</head>
<body>

    <h1>Registration Successful!</h1>

    <h2>Welcome ${user}</h2>

    <a href="${pageContext.request.contextPath}/">
        Go to Home
    </a>

</body>
</html>