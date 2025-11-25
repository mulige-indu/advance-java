<%@page import="org.jsp.dto.Customer"%>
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
	<h1>Purchased Products</h1>
	<table border="1px" cellpadding="5px">
		<thead>
			<tr>
				<th>Product Id</th>
				<th>Product Name</th>
				<th>Product Price</th>
				<th>Remove</th>
			</tr>
		</thead>
			<%
				Customer customer=(Customer)session.getAttribute("customer");
				int id=customer.getId();
				BranchDao branchDao=BranchDao.getBranchDao();
				List<Product> products=branchDao.fetchCustomerPurchased(id);
				for(Product product: products){
			%>
				<tr>
					<td><%=product.getId() %></td>
					<td><%=product.getName() %></td>
					<td><%=product.getPrice() %></td>
					<td>
						<form action="customerPurchased.jsp"  method="post">
						<input type="hidden" name="name" value="<%=product.getName() %>" >
						<button>Remove</button>
						</form>
					</td>
				</tr>
			<%		
				}
			%>
	</table>
		<%
			String name=request.getParameter("name");
			if(name != null && request.getMethod().equals("POST")){
				try{
					Product product=branchDao.fetchProduct(name);
					product.setCustomer(null);
					branchDao.updateProduct(product);
					response.sendRedirect("customerPurchased.jsp");
				}catch(Exception e){
					out.print(e.getMessage());
				}
			}
		%>
	<p><a href="CustomerHome.jsp">Back to Home</a></p>
</body>
</html>