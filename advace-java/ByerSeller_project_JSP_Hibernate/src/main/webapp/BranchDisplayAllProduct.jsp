<%@page import="org.jsp.dto.Product"%>
<%@page import="java.util.List"%>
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
	<h1>Unpurchased Products</h1>
	<table border="1px" cellpadding="5px">
		<thead>
			<tr>
				<th>Product Id</th>
				<th>Product Name</th>
				<th>Product Price</th>
				<th>Branch Id</th>
			</tr>
		</thead>
			<%
				BranchDao branchDao=BranchDao.getBranchDao();
				List<Product> products=branchDao.fetchUnpurchasedProduct();
				for(Product product: products){
			%>
				<tr>
					<td><%=product.getId() %></td>
					<td><%=product.getName() %></td>
					<td><%=product.getPrice() %></td>
					<td><%=product.getBranch().getId() %></td>
				</tr>
			<%		
				}
			%>
	</table>
	<h1>Purchased Products</h1>
	<table border="1px" cellpadding="5px">
		<thead>
			<tr>
				<th>Product Id</th>
				<th>Product Name</th>
				<th>Product Price</th>
				<th>Branch Id</th>
				<th>Customer Id</th>
			</tr>
		</thead>
			<%
				List<Product> products2=branchDao.fetchPurchasedProduct();
				for(Product product: products2){
			%>
				<tr>
					<td><%=product.getId() %></td>
					<td><%=product.getName() %></td>
					<td><%=product.getPrice() %></td>
					<td><%=product.getBranch().getId() %></td>
					<td>
						<form  method="post">
						
						<button><%=product.getCustomer().getId() %></button>
						</form>
					</td>
				</tr>
			<%		
				}
			%>
	</table>
	<p><a href="BranchHome.jsp">Back to Home</a></p>
</body>
</html>