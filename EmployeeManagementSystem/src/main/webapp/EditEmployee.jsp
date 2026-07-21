<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ page import="com.employee.model.Employee"%>

<%
Employee emp = (Employee) request.getAttribute("employee");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Employee</title>

<link rel="stylesheet" href="css/style.css">

</head>
<body>

<h2>Edit Employee</h2>

<form action="UpdateEmployeeServlet"
      method="post"
      enctype="multipart/form-data">

<input type="hidden" name="id" value="<%=emp.getId()%>">

<label>Name</label><br>
<input type="text" name="name"
value="<%=emp.getName()%>">

<br><br>

<label>Email</label><br>
<input type="email" name="email"
value="<%=emp.getEmail()%>">

<br><br>

<label>Phone</label><br>
<input type="text" name="phone"
value="<%=emp.getMobile()%>">

<br><br>

<label>Department</label><br>
<input type="text" name="department"
value="<%=emp.getDepartment()%>">

<br><br>

<label>Salary</label><br>
<input type="text" name="salary"
value="<%=emp.getSalary()%>">

<br><br>

<label>Password</label><br>
<input type="password"
name="password"
value="<%=emp.getPassword()%>">

<br><br>

<label>Employee Photo</label><br>
<%
if(emp.getPhoto() != null && !emp.getPhoto().isEmpty()){
%>

<img src="photos/<%=emp.getPhoto()%>"
     width="100"
     height="100">

<%
}
%>

<br><br>

<input type="file" name="photo">

<br><br>

<input type="submit" value="Update Employee">

</form>
</body>
</html>