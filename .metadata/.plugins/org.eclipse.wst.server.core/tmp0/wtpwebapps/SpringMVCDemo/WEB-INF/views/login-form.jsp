
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Student Registration</title>
</head>
<body>

    <h2>Student Registration Form</h2>

    <form action="${pageContext.request.contextPath}/api/process"
          method="post">

        <table border="1" cellpadding="10">

            <tr>
                <td>Enter Student Name:</td>
                <td>
                    <input type="text" name="studentName" required>
                </td>
            </tr>

            <tr>
                <td>Enter Password:</td>
                <td>
                    <input type="password" name="password" required>
                </td>
            </tr>

            <tr>
                <td colspan="2" align="center">
                    <input type="submit" value="Submit">
                </td>
            </tr>

        </table>

    </form>

</body>
</html>