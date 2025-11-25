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
	<form action="branchlogin" method="post"  style="padding: 20px ;height: 400px; border: 2px solid;width: 400px;display: flex;justify-content: center;align-items: center;flex-direction: column; ">
		<h1>Branch Login</h1>
		<label>Email</label><br>
		<input type="email" value="indu@gmail.com" name="email"><br><br>
		<label>Password</label><br>
		<input type="password" value="indu123" name="password"><br><br>
		<button>Login</button>	
		<h3>If you don't have a account create account <a href="signup.jsp">Click here</a></h3>
		<h3>If your don't branch admin <a href="login.jsp">Click here</a></h3>
	</form>
</section>

<%

%>
</body>
</html>