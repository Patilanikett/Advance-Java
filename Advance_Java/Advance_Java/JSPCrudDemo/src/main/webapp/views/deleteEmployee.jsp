<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="com.app.dao.EmployeeDAO,com.app.bean.Employee" errorPage="error.jsp"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
    int id = Integer.parseInt(request.getParameter("id"));

    Employee e = new Employee();

    e.setEmpId(id);

    boolean ans = EmployeeDAO.deleteEmployee(e);

    if (ans) {
        response.sendRedirect("viewEmployee.jsp");
    } else {
        out.println("Employee Not Deleted!");
    }
%>
	
</body>
</html>