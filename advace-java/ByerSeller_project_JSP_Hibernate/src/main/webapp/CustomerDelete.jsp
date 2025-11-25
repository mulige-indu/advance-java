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
	<form action="CustomerDelete.jsp" method="post">
		<h1>Are you sure to Delete your account</h1>
		<button><a href="CustomerDeleteCnf.jsp">Yes</a></button> <button><a href="CustomerHome.jsp">No</a></button>
	</form>
	
	
</body>
</html>