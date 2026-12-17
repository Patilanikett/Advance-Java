
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Student Details</title>
</head>
<body>

    <jsp:useBean id="s" class="com.app.bean.Student" />

    <jsp:setProperty property="*" name="s" />

    <h2>Student Details</h2>
    <hr>

    Student FName:
    <jsp:getProperty property="fName" name="s" />

    <br><br>

    Student LName:
    <jsp:getProperty property="lName" name="s" />

    <br><br>

    Student Age:
    <jsp:getProperty property="age" name="s" />

    <br><br>

</body>
</html>
