<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<div class="container">

        <h2>Student Login Form</h2>

        <form action="process" method="post">

            <label>Name</label>
            <input type="text"
                   name="txtUserName"
                   placeholder="Enter Your Name"
                   required>

            <br><br>

            <label>Password</label>
            <input type="password"
                   name="txtPassword"
                   placeholder="Enter Your Password"
                   required>

            <br><br>

            <button type="submit">Login</button>

        </form>

    </div>
</body>
</html>