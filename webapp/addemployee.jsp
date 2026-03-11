<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Employee</title>
</head>
<body>
<h1>Add New  Employee</h1>
<form action="addemployee" method="post">
EmpId:<input type="number" name="empId"><br></br>
Name:<input type="text" name="name"><br></br>
Email:<input type="email" name=email><br></br>
age:<input type="number" name=age><br></br>
salary:<input type="number" name="salary"><br></br>
<input type="submit" value="add">
</form>
</body>
</html>