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
		String name=request.getParameter("name");
		String email=request.getParameter("email");
		String password=request.getParameter("password");
		
		try{
			Branch branch2=new Branch();
			branch2.setId(branch.getId());
			branch2.setName(name);
			branch2.setEmail(email);
			branch2.setPassword(password);
		
			BranchDao dao=BranchDao.getBranchDao();
			
			dao.updateBranch(branch2);
			
			session.invalidate();
			
			response.sendRedirect("BranchLogin.jsp");
		}catch(Exception e){
			out.print(e.getMessage());
		}
	%>
</body>
</html>