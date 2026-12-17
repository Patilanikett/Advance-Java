<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="com.app.dao.BookDAO" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Book</title>
</head>
<body>
<jsp:useBean id="book" class="com.app.model.Book"/>
<jsp:setProperty property="*" name="book"/>
<%
 int i = BookDAO.saveBook(book);
if(i>0){
	response.sendRedirect("viewBook.jsp");
	System.out.println("Book Added!!!");
}else {
    System.out.println("Book Not Saved!");
}
%>
</body>
</html>