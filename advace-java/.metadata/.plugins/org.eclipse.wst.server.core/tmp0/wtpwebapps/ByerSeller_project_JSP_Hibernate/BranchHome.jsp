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
 	 
 	 height: 500px;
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
	Branch branch = (Branch) session.getAttribute("branch");
	%>
	<section id="d1">
	<div id="d2">
	<h1>Login as <%= branch.getName() %></h1>
	<form action="BranchProfile.jsp" >
		<button class="c1">Profile</button>
	</form>
	<form action="BranchAddProduct.jsp">
		<button class="c1">Add Product</button>
	</form>
	<form action="BranchFind.jsp">
		<button class="c1">Find Product</button>
	</form>
	<form action="BranchRemoveProduct.jsp">
		<button class="c1">Remove Product</button>
	</form>
	<form action="BranchUpdateProduct.jsp">
		<button class="c1">Update Product</button>
	</form>
	<form action="BranchDisplayProduct.jsp">
		<button class="c1">Display Product</button>
	</form>
	<form action="BranchDisplayAllProduct.jsp">
		<button class="c1">Display All Product</button>
	</form>
	<form action="Logout.jsp"><input type="submit" value="Logout" class="c1"></form>
	</div>
	</section>
</body>
</html>