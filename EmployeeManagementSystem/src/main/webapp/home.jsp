<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>


<%
if(session == null || session.getAttribute("email") == null) {
    response.sendRedirect("index.jsp");
    return;
}
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Home</title>
</head>

<body>

<h1>Welcome to Employee Management System</h1>

<hr>

<a href="addEmployee.jsp">Add Employee</a>

<br><br>

<a href="ViewEmployeeServlet">View Employees</a>

<br><br>

<a href="LogoutServlet">Logout</a>

<br><br>

<a href="DashboardServlet">Dashboard</a>

</body>
</html>