
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%@ include file="views/JSPFile/footer.jsp" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>Library Management System</title>

<link rel="stylesheet" href="views/css/index.css">

</head>
<body>

<div class="main-container">

    <div class="book-icon">📚</div>

    <h1>Library Management System</h1>

    <p class="subtitle">
        Welcome to Our Library Portal
    </p>

    <div class="login-options">

        <!-- Student Login -->
        <div class="login-card">

            <div class="icon">🎓</div>

            <h2>Student Login</h2>

            <p>
                Access your account, search books
                and view issued books.
            </p>

            <a href="views/JSPFile/studentLogin.jsp" class="btn student-btn">
                Student Login
            </a>

        </div>

        <!-- Admin Login -->
        <div class="login-card">

            <div class="icon">👨‍💼</div>

            <h2>Admin Login</h2>

            <p>
                Manage books, students and
                library records.
            </p>

            <a href="views/JSPFile/adminLogin.jsp" class="btn admin-btn">
                Admin Login
            </a>

        </div>

    </div>

    

</div>

</body>
</html>
