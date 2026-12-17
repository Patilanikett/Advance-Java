<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib uri="jakarta.tags.core" prefix="c"%>
    <%@ taglib uri="jakarta.tags.fmt" prefix="fmt"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
<head>
<meta http-equip="Content-Type" content="text/html; charset=UTF-8">
<title>Internationalization</title>

  <c:set var="theLocale" value="${not empty param.theLocale ? param.theLocale : pageContext.request.locale}"/>
  
 <!--
 
    param.theLocale = Read the Locale param sent by Link
    pageContext.request.locale - Read the Locale sent by browser HTTP request
 
   --> 
  
  
  <fmt:setLocale value="${theLocale}"/>
  <fmt:setBundle basename="com.app.mylablels"/>
  
  
</head>
<body>

<a href="i18n-message-test.jsp?theLocale=en_US">English(US)</a>

<a href="i18n-message-test.jsp?theLocale=es_ES">Spanish(ES)</a>

<a href="i18n-message-test.jsp?theLocale=de_DE">German(DE)</a>

<a href="i18n-message-test.jsp?theLocale=mr_IN">Marathi(IN)</a>

<hr>

<fmt:message key="label.greeting"/><br><br>
<fmt:message key="label.firstname"/><i>Rahul</i><br><br>
<fmt:message key="label.lastname"/><i>Pawar</i><br><br>
<fmt:message key="label.welcome"/><br><br>

<hr>

Selected Locale: ${theLocale}

</body>
</html>