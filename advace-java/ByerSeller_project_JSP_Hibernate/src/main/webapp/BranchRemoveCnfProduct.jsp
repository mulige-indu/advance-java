<%@page import="org.jsp.dao.BranchDao"%>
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
		try{
			String name=request.getParameter("name");
			BranchDao branchDao=BranchDao.getBranchDao();
			branchDao.removeProduct(name);
			RequestDispatcher dispatcher=request.getRequestDispatcher("BranchHome.jsp");
			dispatcher.forward(request, response);
		}catch(Exception e){
			out.print(e.getMessage());
		}
		
	%>
</body>
</html>