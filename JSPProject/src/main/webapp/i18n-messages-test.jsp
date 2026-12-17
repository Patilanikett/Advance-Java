
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Internationalization</title>

<c:set var="theLocale"
    value="${not empty param.theLocale ? param.theLocale : pageContext.request.locale}" />

<fmt:setLocale value="${theLocale}" />
<fmt:setBundle basename="com.app.myLabel" var="myBundle" />

</head>
<body>

<a href="i18n-messages-test.jsp?theLocale=en_US">English (US)</a> |
<a href="i18n-messages-test.jsp?theLocale=es_ES">Spanish (ES)</a> |
<a href="i18n-messages-test.jsp?theLocale=de_DE">German (DE)</a> |
<a href="i18n-messages-test.jsp?theLocale=mr_IN">Marathi (IN)</a>

<hr>

<fmt:message key="label.greeting" bundle="${myBundle}" />

<br><br>

<fmt:message key="label.firstname" bundle="${myBundle}" />
<i>Aniket</i>

<br><br>

<fmt:message key="label.lastname" bundle="${myBundle}" />
<i>Patil</i>

<br><br>

<fmt:message key="label.welcome" bundle="${myBundle}" />

<br><br>

<hr>

Selected Locale: ${theLocale}

</body>
</html>
  