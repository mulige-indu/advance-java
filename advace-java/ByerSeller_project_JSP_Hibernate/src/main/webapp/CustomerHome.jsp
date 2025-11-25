<%@page import="org.jsp.dto.Customer"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
	<%
	Customer customer= (Customer) session.getAttribute("customer");
	%>
	<section style="height: 600px;display: flex;justify-content: center;align-items: center;">
	<div style="padding: 20px ;height: 300px; border: 2px solid;width: 400px;gap:20px ;display: flex;justify-content: center;align-items: center;flex-direction: column; ">
	<h1>Login as <%= customer.getName() %></h1>
	<form action="CustomerProfile.jsp">
		<button>Profile</button>
	</form>
	 <form action="CustomerDisplayAllProducts.jsp" method="get">
		<input type="submit" value="Display All Products">
	</form>
	<form action="customerPurchased.jsp" method="get">
		<input type="submit" value="Display Purchased Products">
	</form>
	<form action="Logout.jsp"><input type="submit" value="Logout"></form>
	</div>
	</section>
</body>
</html>