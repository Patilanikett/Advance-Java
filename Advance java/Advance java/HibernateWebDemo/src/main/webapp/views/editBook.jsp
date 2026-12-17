<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<%@ page import="com.app.dao.BookDAO" %>
<%@ page import="com.app.model.Book" %>

<%
int id = Integer.parseInt(request.getParameter("id"));
Book book = BookDAO.getBookById(id);
%>
<h2>Edit Book</h2>

<form action="updateBook.jsp" method="post">

    <input type="hidden" name="id" value="<%=book.getId()%>">

    Book Name:
    <input type="text" name="bookName" value="<%=book.getBookName()%>" required>
    <br><br>

    Author Name:
    <input type="text" name="bookAuthor" value="<%=book.getBookAuthor()%>" required>
    <br><br>

    Book Price:
    <input type="text" name="bookPrice" value="<%=book.getBookPrice()%>" required>
    <br><br>

    <input type="submit" value="Update Book">

</form>
</body>
</html>