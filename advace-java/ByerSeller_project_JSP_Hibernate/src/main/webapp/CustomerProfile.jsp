<%@page import="org.jsp.dao.BranchDao"%>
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
		Customer customer=(Customer) session.getAttribute("customer");
		int id=customer.getId();
		String name =customer.getName();
		String email =customer.getEmail();
		String password =customer.getPassword();
		
	%>

	<form action="CustomerUpdate.jsp" method="post">
		<table>

			<tr>
				<td><label for="id">Id :</label></td>
				<td><input type="number" value=<%=id %> disabled ></td>
			</tr>
			<tr>
				<td><label for="name">Name :</label></td>
				<td><input type="text" id="name" name="name" value=<%=name %>></td>
			</tr>
			<tr>
				<td><label for="email">Email :</label></td>
				<td><input type="email" id="mail" name="mail" value=<%=email %>></td>
			</tr>
			<tr>
				<td><label for="password">Password :</label></td>
				<td><input type="text" id="password" name="password" value=<%=password %>></td>
			</tr>
			<tr>
				<td><button type="reset">Reset</button></td>
				<td><button type="submit">Update</button></td>
			</tr>
		</table>
	</form>
	
	<form action="CustomerDelete.jsp">
		<button>Delete</button>
	</form>
	<p><a href="CustomerHome.jsp">Back to Home</a></p>
</body>
</html>