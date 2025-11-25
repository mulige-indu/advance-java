<%@page import="java.sql.ResultSet"%>
<%@page import="java.sql.PreparedStatement"%>
<%@page import="java.sql.DriverManager"%>
<%@page import="java.sql.Connection"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<%
	String url ="jdbc:mysql://localhost:3306/employee?user=root&password=root";
    Class.forName("com.mysql.cj.jdbc.Driver");
    Connection connection = DriverManager.getConnection(url);
    PreparedStatement statement = connection.prepareStatement("SELECT * FROM employee_info");
    ResultSet set = statement.executeQuery();
    while(set.next()){
    	int id=set.getInt("id");
    	String name=set.getString("name");
    	String email=set.getString("email");
    	String password=set.getString("password");
	%>
	<span>Id:<%=id %></span>
	<span>Name:<%=name %></span>
	<span>Email:<%=email %></span>
	<span>Password:<%=password %></span><br>
	<a href="delete.jsp?id="<%=id %>>delete</a><br>
	<%} %>
</body>
</html>