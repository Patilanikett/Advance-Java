<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Book Registration</title>
</head>
<body>

    <h2>Book Registration Form</h2>

    <form action="addBook.jsp" method="post">

        Book Name:
        <input type="text" name="bookName" required>
        <br><br>

        Author Name:
        <input type="text" name="bookAuthor" required>
        <br><br>

        Price:
        <input type="number" name="bookPrice" step="0.01" required>
        <br><br>

        <input type="submit" value="Submit">

    </form>

</body>
</html>