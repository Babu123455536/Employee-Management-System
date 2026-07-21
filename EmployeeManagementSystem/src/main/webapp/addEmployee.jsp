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

<title>Add Employee</title>

<link rel="stylesheet" href="css/style.css">

</head>

<body>


<div class="header">
    Employee Management System
</div>


<div class="sidebar">

<a href="home.jsp">Home</a>

<a href="AddEmployee.jsp">Add Employee</a>

<a href="ViewEmployeeServlet">View Employees</a>

<a href="DashboardServlet">Dashboard</a>

<a href="LogoutServlet">Logout</a>

</div>



<div class="main">

<div class="card">


<h2>Add Employee</h2>


<form action="AddEmployeeServlet"
      method="post"
      enctype="multipart/form-data">


<label>Name</label>
<input type="text" name="name" required>


<label>Email</label>
<input type="email" name="email" required>


<label>Phone</label>
<input type="text" name="phone" required>


<label>Department</label>
<input type="text" name="department" required>


<label>Salary</label>
<input type="text" name="salary" required>


<label>Password</label>
<input type="password" name="password" required>


<label>Employee Photo</label>

<input type="file" 
       name="photo" 
       accept="image/*" 
       required>


<br><br>


<input type="submit" value="Add Employee">


</form>


</div>

</div>


</body>

</html>