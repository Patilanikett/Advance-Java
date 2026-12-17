<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<html>
<head>
    <title>Customer Form</title>
</head>
<body>

<h2>Customer Registration Form</h2>

<form:form action="${pageContext.request.contextPath}/customer/process"
           modelAttribute="theCustomer" method="POST">

    First Name:
    <form:input path="firstName"/>
    <br><br>

    Last Name:
    <form:input path="lastName"/>
    <form:errors path="lastName" cssStyle="color:red"/>
    <br><br>

    <input type="submit" value="Submit"/>

</form:form>

</body>
</html>
