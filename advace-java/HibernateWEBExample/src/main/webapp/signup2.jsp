<%@page import="org.jsp.dao.UserDao"%>
<%@page import="org.jsp.dto.User"%>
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
	<form action="signup" method="post"  style="padding: 20px ;height: 500px; border: 2px solid;width: 400px;display: flex;justify-content: center;align-items: center;flex-direction: column; ">
		<h1>SignUp</h1>
		<label>Name</label><br>
		<input type="text" value="indu" name="name"><br><br>
		<label>Email</label><br>
		<input type="email" value="indu@gmail.com" name="email"><br><br>
		<label>Password</label><br>
		<input type="password" value="indu123" name="password"><br><br>
		<button>SignUp</button>
	</form>
</section>

<%
String name=request.getParameter("name");
String email=request.getParameter("email");
String password=request.getParameter("password");

if(request.getMethod().equals("POST")) {
	try {
		User user=new User();
		user.setName(name);
		user.setEmail(email);
		user.setPassword(password);
		UserDao dao = UserDao.getUserDao();
		dao.SaveUser(user);
	} catch (Exception e) {
		out.println(e.getMessage());
	}
}
%>
</body>
</html>