
<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>


<%@ page import="java.util.List" %>
<%@ page import="com.employee.model.Employee" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View Employees</title>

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


<h1>Employee List</h1>



<%
String msg = (String)session.getAttribute("msg");

if(msg != null){
%>

<h3 style="color:green;">
<%=msg%>
</h3>

<%
session.removeAttribute("msg");
}
%>

<form action="SearchEmployeeServlet" method="get">

<input class="search-box"
type="text"
name="keyword"
placeholder="Enter name or email">

<input type="submit" value="Search">

</form>


<br>


<div class="table-container">


<table>

<tr>

<th>ID</th>
<th>Photo</th>
<th>Name</th>
<th>Email</th>
<th>Mobile</th>
<th>Department</th>
<th>Salary</th>
<th>Action</th>

</tr>


<%

List<Employee> list =
(List<Employee>)request.getAttribute("employeeList");


if(list != null)
{

for(Employee emp : list)

{

%>


<tr>

<td><%=emp.getId()%></td>

<td>
<%
if (emp.getPhoto() != null && !emp.getPhoto().isEmpty()) {
%>
    <img src="uploads/<%=emp.getPhoto()%>"
         width="80"
         height="80"
         style="border-radius:5px;">
<%
} else {
%>
    No Photo
<%
}
%>
</td>

<td><%=emp.getName()%></td>

<td><%=emp.getEmail()%></td>

<td><%=emp.getMobile()%></td>

<td><%=emp.getDepartment()%></td>

<td><%=emp.getSalary()%></td>



<td style="white-space: nowrap;">

    <a href="EditEmployeeServlet?id=<%=emp.getId()%>" 
       class="btn edit-btn">
        Edit
    </a>

    <a href="DeleteEmployeeServlet?id=<%=emp.getId()%>" 
       class="btn delete-btn"
       onclick="return confirm('Are you sure you want to delete?');">
        Delete
    </a>

</td>

</tr>


<%

}

}

%>


</table>


</div>


<br>


<a href="home.jsp">Back Home</a>


</div>


</body>

</html>