
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>

<%@ page import="java.util.List, java.util.ArrayList" %>
<%@ page import="com.app.bean" %>

<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Customer List</title>
</head>
<body>

<%
    List<Customer> list = new ArrayList<Customer>();

    list.add(new Customer("rahul", "pawar", true));
    list.add(new Customer("arti", "pawar", true));
    list.add(new Customer("kalpana", "pawar", true));
    list.add(new Customer("priyanka", "pawar", true));
    list.add(new Customer("kunal", "pawar", true));

    pageContext.setAttribute("list", list);
%>

<table border="1">

<tr>
    <th>fName</th>
    <th>lName</th>
    <th>Status</th>
</tr>

<c:forEach var="i" items="${list}">

<tr>
    <td>${i.firstName}</td>
    <td>${i.lastName}</td>

    <c:choose>
        <c:when test="${i.status}">
            <td>Active</td>
        </c:when>

        <c:otherwise>
            <td>InActive</td>
        </c:otherwise>
    </c:choose>

</tr>

</c:forEach>

</table>

</body>
</html>
