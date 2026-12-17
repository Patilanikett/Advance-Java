<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
	<form action="process.jsp" method="post"">

        <table>

            <tr>
                <td><label>Enter First Name</label></td>
                <td>
                    <input type="text" name="fName" placeholder="Enter First Name">
                </td>
            </tr>

            <tr>
                <td><label>Enter Last Name</label></td>
                <td>
                    <input type="text" name="lName" placeholder="Enter Last Name">
                </td>
            </tr>
            
            <tr>
                <td><label>Enter Your Age</label></td>
                <td>
                    <input type="text" name="age" placeholder="Enter Age">
                </td>
            </tr>

            <tr>
                <td colspan="2">
                    <button type="submit">Register</button>
                </td>
            </tr>

        </table>

    </form>
</body>
</html>