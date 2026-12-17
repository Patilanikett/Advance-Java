<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>View Books</title>
</head>
<body>

<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<table border="1">

<tr>
    <th>Id</th>
    <th>Book Name</th>
    <th>Book Author</th>
    <th>Book Price</th>
    <th>Edit Book</th>
    <th>Delete Book</th>
</tr>

<c:forEach items="${sessionScope.list}" var="t">

<tr>

    <td>${t.id}</td>

    <td>${t.bookName}</td>

    <td>${t.bookAuthor}</td>

    <td>${t.bookPrice}</td>

    <td>
        <a href="/views/editBook.jsp?id=${t.id}">Edit</a>
    </td>

    <td>
        <a href="${pageContext.request.contextPath}/serv1?action=delete&id=${t.id}">Delete</a>
    </td>

</tr>

</c:forEach>

</table>

</body>
</html>