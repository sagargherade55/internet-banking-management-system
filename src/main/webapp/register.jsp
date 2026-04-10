<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>i'am register page</title>
</head>
<body>
   <form action="register" method="post">
    Name: <input type="text" name="name" required="required"><br>
    Email: <input type="email" name="email" required="required"><br>
    Password: <input type="password" name="password" required="required"><br>
    <input type="submit" value="Register">
   </form>
</body>
</html>