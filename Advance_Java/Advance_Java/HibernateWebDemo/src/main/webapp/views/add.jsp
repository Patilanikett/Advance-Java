
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Book</title>

<link rel="stylesheet" href="css/add.css">

</head>

<body>

<!-- Header -->
<header class="header">
    <h1>Hibernate Web Demo</h1>
</header>

<!-- Navigation -->
<nav class="navbar">
    <a href="../index.jsp">Home</a>
    <a href="add.jsp">Add Books</a>
    <a href="../serv1">View Books</a>
</nav>

<!-- Main Content -->
<main class="container">

    <h2>Add New Book</h2>

    <form action="addBook.jsp" method="post">

        <table>

            <tr>
                <td>Enter Book Name:</td>
                <td>
                    <input type="text" name="bookName"
                        placeholder="Enter Book Name" required>
                </td>
            </tr>

            <tr>
                <td>Enter Book Author:</td>
                <td>
                    <input type="text" name="bookAuthor"
                        placeholder="Enter Author Name" required>
                </td>
            </tr>

            <tr>
                <td>Enter Book Price:</td>
                <td>
                    <input type="number" name="bookPrice"
                        placeholder="Enter Book Price"
                        min="0" step="0.01" required>
                </td>
            </tr>

            <tr>
                <td></td>
                <td>
                    <input type="submit" value="Add Book" class="btn">
                </td>
            </tr>

        </table>

    </form>

</main>

<!-- Footer -->
<footer class="footer">
    <p>Developed by: Ashish Bansode | Hibernate Web Demo</p>
    <p>&copy; 2026 All Rights Reserved</p>
</footer>

</body>
</html>
