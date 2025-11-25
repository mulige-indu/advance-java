<%@page import="java.util.List"%> <!-- Directive Tag -->
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<%! static int x=20;  %> <!-- Declaration in class block -->
	<%!public int test(){
		return 100;
		}%> <!-- Declaration in class block -->
	<%String email=request.getParameter("email");%> <!-- Scriptlet Service(DoPost,DoGet.....) -->
	<h1>
	this value is
	<%=test() %></h1><!--  Expression Tag_ out.println(---) -->
</body>
</html>