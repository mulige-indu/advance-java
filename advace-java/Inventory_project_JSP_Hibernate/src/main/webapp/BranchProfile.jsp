<%@page import="org.jsp.dao.BranchDao"%>
<%@page import="org.jsp.dto.Branch"%>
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
		Branch branch=(Branch) session.getAttribute("branch");
		int id=branch.getId();
		String name =branch.getName();
		String email =branch.getEmail();
		String password =branch.getPassword();
		
	%>

	<form action="BranchUpdate.jsp" method="post">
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
				<td><label for="mail">Email :</label></td>
				<td><input type="email" id="mail" name="email" value=<%=email %>></td>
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
	
	<form action="BranchDeleteCnf.jsp">
		<button>Delete</button>
	</form>
	<p><a href="BranchHome.jsp">Back to Home</a></p>
</body>
</html>