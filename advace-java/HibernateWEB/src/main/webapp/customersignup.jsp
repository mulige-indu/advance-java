<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<section style="height: 600px;display: flex;justify-content: center;align-items: center;">
	<form action="customersignup" method="post"  style="padding: 20px ;height: 500px; border: 2px solid;width: 400px;display: flex;justify-content: center;align-items: center;flex-direction: column; ">
		<h1>Customer SignUp</h1>	
		<label>Name</label><br>
		<input type="text" value="indu" name="name"><br><br>
		<label>Email</label><br>
		<input type="email" value="indu@gmail.com" name="email"><br><br>
		<label>Password</label><br>
		<input type="password" value="indu123" name="password"><br><br>
		<button>SignUp</button>
		<h3>If you have a account create account <a href="customerlogin.jsp">Click here</a></h3>
	</form>
</section>
</body>
</html>