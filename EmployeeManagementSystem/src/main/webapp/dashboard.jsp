<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%
if(session == null || session.getAttribute("email") == null){
    response.sendRedirect("index.jsp");
    return;
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Dashboard</title>
<link rel="stylesheet" href="css/style.css">
</head>

<body>

<div class="header">
    Employee Management System
</div>

<div class="sidebar">
    <a href="home.jsp">🏠 Home</a>
    <a href="AddEmployee.jsp">➕ Add Employee</a>
    <a href="ViewEmployeeServlet">👨‍💼 View Employees</a>
    <a href="DashboardServlet">📊 Dashboard</a>
    <a href="LogoutServlet">🚪 Logout</a>
</div>

<div class="main">

    <h1>Dashboard</h1>

    <div style="display:flex; gap:20px; flex-wrap:wrap;">

        <div class="card">
            <h2>Total Employees</h2>
            <h1>${totalEmployees}</h1>
        </div>


        <div class="card">
            <h2>Total Departments</h2>
            <h1>${totalDepartments}</h1>
        </div>


        <div class="card">
            <h2>Total Salary</h2>
            <h1>₹ ${totalSalary}</h1>
        </div>


        <div class="card">
            <h2>Date</h2>
            <h1>
                <%= new java.text.SimpleDateFormat("dd-MM-yyyy").format(new java.util.Date()) %>
            </h1>
        </div>

    </div>

</div>

</body>

</html>