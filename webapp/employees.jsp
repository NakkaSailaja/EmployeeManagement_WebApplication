<%@ page language="java" import="java.util.*, com.model.*" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Employees</title>
</head>
<body>
<h1>welcome <%=session.getAttribute("email") %></h1>

<a href=addemployee.jsp>ADD Employee</a><br></br>
<table border="1">
<tr>
<th>Employee ID</th>
<th>name</th>
<th>email</th>
<th>age</th><
<th>salary</th>
</tr>
<%
List<Employees>emplist= (List<Employees>)request.getAttribute("emplist");    
 for(Employees emp:emplist){
	 %>
	 
	<tr>
	   <td><%=emp.getEmpId()%></td>
	   <td><%=emp.getName()%></td>
	   <td><%=emp.getEmail()%></td>
	   <td><%=emp.getAge()%></td>
	   <td><%=emp.getSalary()%></td>
	   	   	   
	 </tr>



<% }%>




</table>
</body>
</html>