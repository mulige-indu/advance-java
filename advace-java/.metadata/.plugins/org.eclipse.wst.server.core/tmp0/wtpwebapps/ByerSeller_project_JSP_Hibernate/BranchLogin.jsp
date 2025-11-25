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
  <section id="d1">
	<form action="BranchLogin.jsp" method="post" id="d2">
				<h1>Seller Login</h1>
				<label for="email">Email :</label>
				<input type="email" id="email" name="email" value="indu@gmail.com">
				<label for="password">Name :</label>
				<input type="password" id="password" name="password" value="indu123">
				<button type="reset" class="c1">Reset</button>
				<button type="submit"  class="c1">Submit</button>
	<p>Don't have an account <a href="BranchSignup.jsp">Sign-Up</a></p>
	<p> <a href="WelcomePage.jsp">Back To Welcome Page</a></p>
	</form>
	<%
	String email = request.getParameter("email");
	String password = request.getParameter("password");
	if (email != null && password != null && request.getMethod().equals("POST")) {

		BranchDao dao = BranchDao.getBranchDao();
		try {
			Branch branch =dao.loginBranchEmail(email);
			if(branch.getPassword().equals(password)) {	
				RequestDispatcher rd= request.getRequestDispatcher("BranchHome.jsp");
				session.setAttribute("branch",branch );
				rd.forward(request, response);
			}else {
				out.println("wrong password");
			}
		} catch (Exception e) {
			out.println("wrong email");
		}
	}
	%>
	</section>
</body>
</html>