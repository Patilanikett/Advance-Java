
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>Student Login</title>

<link rel="stylesheet" href="views/css/studentLogin.css">

</head>
<body>

<div class="login-container">

    <div class="book-icon">🎓</div>

    <h1>Student Login</h1>

    <p class="subtitle">
        Welcome to Library Management System
    </p>

    <form action="${pageContext.request.contextPath}/StudentLoginServlet"method="post">

        <div class="input-group">
            <label>Student ID</label>
            <input type="text" name="txtStudentId"
                placeholder="Enter your Student ID" required>
        </div>

        <div class="input-group">
            <label>Password</label>
            <input type="password" name="txtPassword"
                placeholder="Enter your Password" required>
        </div>

        <div class="options">
            <label>
                <input type="checkbox" name="rememberMe">
                Remember Me
            </label>

            <a href="forgotPassword.jsp">Forgot Password?</a>
        </div>

        <button type="submit">Login</button>

    </form>

    <p class="register-link">
        Don't have an account?
        <a href="studentRegister.jsp">Register Here</a>
    </p>

    <a href="../index.jsp" class="back-link">
        ← Back to Home
    </a>

    <footer>
        © 2026 Library Management System
    </footer>

</div>

</body>
</html>
