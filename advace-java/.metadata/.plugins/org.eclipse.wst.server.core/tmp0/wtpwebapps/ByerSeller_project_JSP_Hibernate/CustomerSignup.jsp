<%@page import="org.hibernate.internal.build.AllowSysOut"%>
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
	<form action="CustomerSignup.jsp" method="post" style="padding: 20px ;height: 500px; border: 2px solid;width: 400px;gap:20px ;display: flex;justify-content: center;align-items: center;flex-direction: column; ">
				<h1>Customer Sign-up</h1>  
				<label for="name">Name :</label>
				<input type="text" id="name" name="name" value="indu">
				<label for="email">Email :</label>
				<input type="email" id="email" name="email" value="indu@gmail.com">
				<label for="password">Name :</label>
				<input type="password" id="password" name="password" value="indu123">
				<button type="reset">Reset</button>
				<button type="submit">Submit</button>
	<p>Already have an account <a href="CustomerLogin.jsp">Log-In</a></p>
	</form>
	
	<%
		String name= request.getParameter("name");
		String email= request.getParameter("email");
		String password= request.getParameter("password");
		if(name != null && email != null && password != null && request.getMethod().equals("POST")){
			try{
				
				Customer customer= new Customer();
				customer.setName(name);
				customer.setEmail(email);
				customer.setPassword(password);
				
				BranchDao dao= BranchDao.getBranchDao();
				dao.saveCustomer(customer);
				response.sendRedirect("CustomerLogin.jsp");
			}catch(Exception e){
				out.print(e.getMessage());
			}
		}
	%>
	</section>
</body>
</html>