<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<%@ page import="com.app.dao.EmployeeDAO" %>
<%@ page import="com.app.bean.Employee" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Edit Employee</title>
</head>

<body>

<center>

<h2>Edit Employee Registration Form</h2>

<%
    Employee e = null;

    try {

        String idValue = request.getParameter("id");

        if (idValue == null || idValue.trim().isEmpty()) {
            out.println("Employee ID is missing.");
            return;
        }

        int id = Integer.parseInt(idValue);

        e = EmployeeDAO.getEmployeeById(id);

        if (e == null) {
            out.println("Employee Not Found");
            return;
        }

    } catch (NumberFormatException ex) {

        out.println("Invalid Employee ID.");
        return;

    } catch (Exception ex) {

        application.log("Error while fetching employee", ex);

        out.println("Unable to fetch employee details.");
        return;
    }
%>

<form action="editEmp.jsp" method="post">

    <input type="hidden" name="empId"
           value="<%= e.getEmpId() %>">

    <table>

        <tr>
            <td>Name:</td>
            <td>
                <input type="text"
                       name="empName"
                       value="<%= e.getEmpName() %>"
                       required>
            </td>
        </tr>

        <tr>
            <td>Password:</td>
            <td>
                <input type="password"
                       name="empPassword"
                       placeholder="Enter new password">

                <small>Leave blank to keep old password</small>
            </td>
        </tr>

        <tr>
            <td>Email:</td>
            <td>
                <input type="email"
                       name="empEmail"
                       value="<%= e.getEmpEmail() %>"
                       required>
            </td>
        </tr>

        <tr>
            <td>Age Group:</td>
            <td>

                <select name="ageGroup" required>

                    <option value="Below 18"
                        <%= "Below 18".equals(e.getAgeGroup())
                            ? "selected" : "" %>>
                        Below 18
                    </option>

                    <option value="18-25"
                        <%= "18-25".equals(e.getAgeGroup())
                            ? "selected" : "" %>>
                        18-25
                    </option>

                    <option value="26-35"
                        <%= "26-35".equals(e.getAgeGroup())
                            ? "selected" : "" %>>
                        26-35
                    </option>

                    <option value="36-45"
                        <%= "36-45".equals(e.getAgeGroup())
                            ? "selected" : "" %>>
                        36-45
                    </option>

                    <option value="Above 45"
                        <%= "Above 45".equals(e.getAgeGroup())
                            ? "selected" : "" %>>
                        Above 45
                    </option>

                </select>

            </td>
        </tr>

        <tr>
            <td>Gender:</td>
            <td>

                <input type="radio"
                       name="gender"
                       value="Male"
                       <%= "Male".equals(e.getGender())
                           ? "checked" : "" %>>
                Male

                <input type="radio"
                       name="gender"
                       value="Female"
                       <%= "Female".equals(e.getGender())
                           ? "checked" : "" %>>
                Female

                <input type="radio"
                       name="gender"
                       value="Other"
                       <%= "Other".equals(e.getGender())
                           ? "checked" : "" %>>
                Other

            </td>
        </tr>

        <tr>
            <td colspan="2">
                <button type="submit">
                    Update Employee
                </button>
            </td>
        </tr>

    </table>

</form>

<br>

<a href="viewEmployee.jsp">Back to Employee List</a>

</center>

</body>
</html>