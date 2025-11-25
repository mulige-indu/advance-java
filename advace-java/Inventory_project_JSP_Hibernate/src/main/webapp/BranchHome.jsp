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
	Branch branch = (Branch) session.getAttribute("branch");
	%>
	<section style="height: 600px;display: flex;justify-content: center;align-items: center;">
	<div style="padding: 20px ;height: 500px; border: 2px solid;width: 400px;gap:20px ;display: flex;justify-content: center;align-items: center;flex-direction: column; ">
	<h1>Login as <%= branch.getName() %></h1>
	<form action="BranchProfile.jsp" >
		<button>Profile</button>
	</form>
	<form action="BranchAddProduct.jsp">
		<button>Add Product</button>
	</form>
	<form action="BranchRemoveProduct.jsp">
		<button>Remove Product</button>
	</form>
	<form action="BranchUpdateProduct.jsp">
		<button>Update Product</button>
	</form>
	<form action="BranchDisplayProduct.jsp">
		<button>Display Product</button>
	</form>
	<form action="BranchDisplayAllProduct.jsp">
		<button>Display All Product</button>
	</form>
	<form action="Logout.jsp"><input type="submit" value="Logout"></form>
	</div>
	</section>
</body>
</html>