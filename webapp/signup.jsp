<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>SignUp</title>
</head>
<body>
<form action="signup" method="post">
<h1>SignUp</h1>
<label for="email">Email:</label>
<input type="email" name="email" placeholder="enter email"/><br><br>
<label for="password" >Password:</label>
<input type="password" name="password" placeholder="enetr password"><br><br>
<label for="confirmPassword">Confirm Password</label>
<input type="text" name="confirmPassword" placeholder="enter password again"/>
<input type="submit" value="SignUp"/>
<h2>If You are Existing User?<a href="index.html">Login</a></h2>
</form>
</body>
</html>