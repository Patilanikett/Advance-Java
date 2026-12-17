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

<%
    int id = Integer.parseInt(request.getParameter("id"));

    int i = BookDAO.deleteBook(id);

    if(i > 0) {
        response.sendRedirect("viewBook.jsp");
    }
%>

</body>
</html>