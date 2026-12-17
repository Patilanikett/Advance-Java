
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Update Book</title>
</head>
<body>

<%@ page import="com.app.dao.BookDAO" %>

<jsp:useBean id="book" class="com.app.model.Book">
</jsp:useBean>

<jsp:setProperty property="*" name="book"/>

<%
    int i = BookDAO.editBook(book);

    if(i > 0) {
        response.sendRedirect("../serv1");
    }
%>

</body>
</html>
