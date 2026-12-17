<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"  %>
    <%@ taglib uri="jakarta.tags.core" prefix="c" %>
    <%@ taglib uri="jakarta.tags.fmt" prefix="fmt" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Internationalization</title>

<c:set var="theLocale" value="${not empty param.theLocale ? param.theLocale : pageContext.request.locale}"/>

<fmt:setLocale value="${theLocale}"/>
<fmt:setBundle basename="com.app.myLabels"/>

</head>
<body>
<a href="i18n-messages-test.jsp?theLocale=en_US">English(US)</a>
<a href="i18n-messages-test.jsp?theLocale=es_ES">Spanish(ES)</a>
<a href="i18n-messages-test.jsp?theLocale=de_DE">German(DE)</a>
<a href="i18n-messages-test.jsp?theLocale=mr_IN">Marathi(IN)</a>
<a href="i18n-messages-test.jsp?theLocale=hi_IN">Hindi(IN)</a>

<fmt:setLocale value ="${theLocale}"/>

<fmt:setBundle basename="com.app.mylabels"/>
<hr>

<fmt:message key="label.greeting"/><br><br>

<fmt:message key="label.firstname"/><i> : Ashish</i><br><br>

<fmt:message key="label.lastname"/><i> : Bansode</i><br><br>

<fmt:message key="label.welcome"/><br><br>



<hr>







Selected Locale: ${theLocale}
</body>
</html>