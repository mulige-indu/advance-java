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
 <style>
 #d1{
 	height: 700px;
 	display: flex;
 	justify-content: center;
 	align-items: center;
 }
 #d2{
 	 
 	 height: 300px;
 	 width: 400px;
 	 gap:20px;
 	 display: flex;
 	 justify-content: center;
 	 align-items: center;
 	 flex-direction: column; 
 	padding: 20px ;
 	border-radius: 16px;	
 	box-shadow: rgba(50, 50, 93, 0.25) 0px 50px 100px -20px, rgba(0, 0, 0, 0.3) 0px 30px 60px -30px, rgba(10, 37, 64, 0.35) 0px -2px 6px 0px inset;
 }
 .c1{
 	border-radius: 6px;
 }
 </style>
	<%
		Branch branch=(Branch) session.getAttribute("branch");
		int id=branch.getId();
		String name =branch.getName();
		String email =branch.getEmail();
		String password =branch.getPassword();
		
	%>
<section id="d1">
	<form action="BranchUpdate.jsp" method="post" id="d2">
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
				<td><button type="reset" class="c1">Reset</button></td>
				<td><button type="submit" class="c1">Update</button></td>
			</tr>
		</table>
	
	<form action="BranchDeleteCnf.jsp">
		<button class="c1">Delete</button>
	<p><a href="BranchHome.jsp">Back to Home</a></p>
	</form>
	</form>
	</section>
</body>
</html>