<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Search Employee</title>
</head>
<body>

<h2>Search Employee</h2>

<form action="SearchEmployeeServlet" method="get">

Enter Employee Name:

<br><br>

<input type="text" name="name" required>

<br><br>

<input type="submit" value="Search">

</form>

<br>

<a href="home.jsp">Back</a>

</body>
</html>