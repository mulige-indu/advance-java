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
<section id="d1">
	<div id="d2">
	<h1>Seller-buyer Management System</h1>
	<form action="BranchLogin.jsp">
		<button class="c1">Seller</button>
	</form>
	<br>
	<form action="CustomerLogin.jsp">
		<button class="c1">Customer</button>
	</form>
	</div>
</section>
</body>
</html>