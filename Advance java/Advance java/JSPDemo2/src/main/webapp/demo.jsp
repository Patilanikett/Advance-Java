<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    <%@ taglib uri="jakarta.tags.core" prefix="c" %>
    <%@ taglib uri="jakarta.tags.functions" prefix="fn" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>

<c:set var="num" value="200"></c:set>
<c:out value="${12>10}"></c:out>
<c:out value="${num}"></c:out>
<c:set var="fName" value="rahul"></c:set>
<c:out value="${fn:toUpperCase(fName)}"></c:out>
</body>
</html>