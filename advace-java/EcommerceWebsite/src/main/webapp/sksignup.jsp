<%@page import="java.sql.ResultSet"%>
<%@page import="java.sql.PreparedStatement"%>
<%@page import="java.sql.DriverManager"%>
<%@page import="java.sql.Connection"%>
<%@page import="java.io.PrintWriter"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<br><br>
	<table border="2px solid" height=400px width=400px align="center">
		<tr>
			<td>
			<h1 align="sksignup">SignUp</h1><br>
			<form action="signup" method="post" align="center">
			<label>Id</label><br><br>
			<input type="number" name="id" value="1"><br><br>
			<label>Name</label><br><br>
			<input type="text" name="name" value="indu"><br><br>
			<label>Email</label><br><br>
			<input type="email" name="email" value="indu@gmail.com"><br><br>
			<label>Address</label><br><br>
			<input type="text" name="address" value="malakpet"><br><br>
			<label>Contact</label><br><br>
			<input type="number" name="contact" value="7246578428"><br><br>
			<label>Password</label><br><br>
			<input type="password" name="password" value="indu123"><br><br>
			<button>Signup</button>
			
			<h3>If You Already Have An Account <a href="login.html">Click Here</a></h3>
			</form>
			</td>
		</tr>
	</table>
	<%
	String name=request.getParameter("name");
	String email=request.getParameter("email");
	String address=request.getParameter("address");
	String contact=request.getParameter("contact");
	String password=request.getParameter("password");
	PrintWriter pw=response.getWriter();
	Class.forName("com.mysql.cj.jdbc.Driver");
	Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/ecommerce","root","root");
	PreparedStatement ps=connection.prepareStatement("select * from shopkeeper where email=?");
	ps.setString(1, email);
	ResultSet set=ps.executeQuery();
	if(set.next()){
		RequestDispatcher rd=request.getRequestDispatcher("sksignup");
	%>
	
	int id=getId();
	String sid=id;
	<%
	}
	%>
</body>
</html>