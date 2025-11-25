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
<section style="height: 600px;display: flex;justify-content: center;align-items: center;">
		<form action="CustomerLogin.jsp" method="post" style="padding: 20px ;height: 500px; border: 2px solid;width: 400px;gap:20px ;display: flex;justify-content: center;align-items: center;flex-direction: column; ">
				<h1>Customer Log-in</h1>
				<label for="email">Email :</label>
				<input type="email" id="email" name="email" value="indu@gmail.com">
				<label for="password">Name :</label>
				<input type="password" id="password" name="password" value="indu123">
				<button type="reset">Reset</button>
				<button type="submit">Submit</button>
	<p>Don't have an account <a href="CustomerSignup.jsp">Sign-Up</a></p>
	<p> <a href="WelcomePage.jsp">Back To Welcome Page</a></p>
	</form>
	<%
	String email = request.getParameter("email");
	String password = request.getParameter("password");
	if (email != null && password != null && request.getMethod().equals("POST")) {

		BranchDao dao = BranchDao.getBranchDao();
		try {
			Customer customer=dao.loginCustomerMail(email);
			if(customer.getPassword().equals(password)) {	
				RequestDispatcher rd= request.getRequestDispatcher("CustomerHome.jsp");
				session.setAttribute("customer",customer );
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