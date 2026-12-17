
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>

<%@ page import="com.app.bean.Student" %>
<%@ page import="java.util.List, java.util.ArrayList" %>

<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Student Eligibility</title>
</head>
<body>

<%
    List<Student> list = new ArrayList<Student>();

    list.add(new Student("Rahul", "Pawar", 18));
    list.add(new Student("Tanmay", "Pawar", 19));
    list.add(new Student("Piyush", "Pawar", 20));
    list.add(new Student("Gaurav", "Pawar", 17));

    pageContext.setAttribute("list", list);
%>

<table border="1">

<tr>
    <th>fName</th>
    <th>lName</th>
    <th>Age</th>
    <th>Status</th>
</tr>

<c:forEach var="i" items="${list}">

<tr>
    <td>${i.firstName}</td>
    <td>${i.lastName}</td>
    <td>${i.age}</td>

    <c:if test="${i.age >= 18}">
        <td>Eligible</td>
    </c:if>

    <c:if test="${i.age < 18}">
        <td>-</td>
    </c:if>

</tr>

</c:forEach>

</table>

</body>
</html>
