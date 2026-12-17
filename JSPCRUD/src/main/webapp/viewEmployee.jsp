
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<%@ page import="java.util.List" %>
<%@ page import="com.app.dao.EmployeeDAO" %>
<%@ page import="com.app.bean.Employee" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>View Employees</title>
</head>
<body>

    <h2>Employee Details</h2>

    <a href="index.html">Add New Employee</a>

    <br><br>

    <table border="1" cellpadding="8">

        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Email</th>
            <th>Gender</th>
            <th>Age Group</th>
            <th>Terms Accepted</th>
            <th>Actions</th>
        </tr>

        <%
            try {
                List<Employee> list = EmployeeDAO.getAllEmployee();

                for (Employee e : list) {
        %>

        <tr>
            <td><%= e.getEmpId() %></td>
            <td><%= e.getEmpName() %></td>
            <td><%= e.getEmpEmail() %></td>
            <td><%= e.getGender() %></td>
            <td><%= e.getAgeGroup() %></td>
            <td><%= e.isTermsAccepted() ? "Yes" : "No" %></td>

            <td>
                <a href="editEmployee.jsp?id=<%= e.getEmpId() %>">Edit</a>

                |

                <a href="deleteEmployee.jsp?id=<%= e.getEmpId() %>"
                   onclick="return confirm('Are you sure you want to delete this employee?');">
                    Delete
                </a>
            </td>
        </tr>

        <%
                }

            } catch (Exception ex) {
                out.println("Error: " + ex.getMessage());
            }
        %>

    </table>

</body>
</html>
