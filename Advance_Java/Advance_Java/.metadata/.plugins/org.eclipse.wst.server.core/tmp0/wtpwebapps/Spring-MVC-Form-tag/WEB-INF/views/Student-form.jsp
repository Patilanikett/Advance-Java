<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    <%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<h1>Student Form</h1>
<hr>

<form:form action="Process"
           modelAttribute="theStudent"
           method="post">

    <table border ="1">

        <tr>
            <td>Enter First Name:</td>
            <td>
                <form:input path="firstName"/>
            </td>
        </tr>

        <tr>
            <td>Enter Last Name:</td>
            <td>
                <form:input path="lastName"/>
            </td>
        </tr>

        <tr>
            <td>Select Country:</td>
            <td>
                <form:select path="country">
                    <form:options
                        items="${theStudent.countryOptions}"/>
                </form:select>
            </td>
        </tr>

        <tr>
            <td>Select Language:</td>
            <td>
                <form:radiobutton path="language"
                                  value="Java"/>Java

                <form:radiobutton path="language"
                                  value="Spring"/>Spring

                <form:radiobutton path="language"
                                  value="Spring Boot"/>Spring Boot
            </td>
        </tr>

        <tr>
            <td>Select Operating Systems:</td>
            <td>
                <form:checkbox path="operatingSystem"
                               value="Windows"/>Windows

                <form:checkbox path="operatingSystem"
                               value="Mac"/>Mac

                <form:checkbox path="operatingSystem"
                               value="Linux"/>Linux
            </td>
        </tr>

        <tr>
            <td></td>
            <td>
                <form:button value ="submit">Submit</form:button>
            </td>
        </tr>

    </table>

</form:form>

</body>
</html>