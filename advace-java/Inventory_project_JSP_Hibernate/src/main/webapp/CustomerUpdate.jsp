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
		String name=request.getParameter("name");
		String email=request.getParameter("email");
		String password=request.getParameter("password");
		
		try{
			Customer customer2=new Customer();
			customer2.setId(customer.getId());
			customer2.setName(name);
			customer2.setEmail(email);
			customer2.setPassword(password);
		
			BranchDao dao=BranchDao.getBranchDao();
			
			dao.updateCustomer(customer2);
			
			session.invalidate();
			
			response.sendRedirect("CustomerLogin.jsp");
		}catch(Exception e){
			out.print(e.getMessage());
		}
	%>
</body>
</html>