<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="java.util.List,com.app.model.Book,com.app.dao.BookDAO"%>
    <%@ taglib uri="jakarta.tags.core" prefix="c"%>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>view Book</title>
<link rel="stylesheet" href="views/css/index.css">
</head>
<body>



<!-- Header -->
<header class="header">
    <h1>Hibernate Web Demo</h1>
</header>

<!-- Navigation -->
<nav class="navbar">
    <a href="./index.jsp">Home</a>
    <a href="views/add.jsp">Add Books</a>
    <a href="serv1">View Books</a>
</nav>

<!-- Main Content -->
<main class="container">

    <h2>Book Details</h2>

    <div class="table-container">

        <table class="book-table" border="1">

            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Author</th>
                <th>Price</th>
                <th>Edit</th>
                <th>Delete</th>
            </tr>

            <c:forEach items="${sessionScope.list}" var="t">

                <tr>
                    <td>${t.id}</td>
                    <td>${t.bookName}</td>
                    <td>${t.bookAuthor}</td>
                    <td>${t.bookPrice}</td>

                    <td>
                        <a href="views/editBook.jsp?id=${t.id}"
                           class="edit-btn">Edit</a>
                    </td>

                    <td>
                        <a href="views/deleteBook.jsp?id=${t.id}"
                           class="delete-btn">Delete</a>
                    </td>
                </tr>

            </c:forEach>

        </table>

    </div>

</main>

<!-- Footer -->
<footer class="footer">
    <p>Developed by: Ashish Bansode | Hibernate Web Demo</p>
    <p>&copy; 2026 All Rights Reserved</p>
</footer>



</body>
</html>