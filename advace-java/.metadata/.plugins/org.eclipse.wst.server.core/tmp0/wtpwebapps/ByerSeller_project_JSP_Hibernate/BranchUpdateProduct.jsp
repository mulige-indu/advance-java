<%@page import="org.jsp.dto.Product"%>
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
	 <form action="BranchUpdateProduct.jsp" method="post">
        <h3>Enter Product name to Update:</h3>
        <input type="text" name="name" required>
        <button>Update</button>
    </form>
    <%
    	String name=request.getParameter("name");
    	if(name!=null && request.getMethod().equals("POST")){
    		
    		try{
    			BranchDao branchDao=BranchDao.getBranchDao();
        		Product product= branchDao.fetchProduct(name);
        		product.getName();
     %>			
     			<form action="BranchUpdateCnfProduct.jsp" method="post">
	     			<h3>Update the product</h3>
	   				<table border="1" cellpadding="5">
	        		<tr><td>ID:</td><td><input type="number" name="id" value=<%=product.getId()%> disabled><input type="hidden" name="id" value=<%=product.getId()%>></td></tr>
	        		<tr><td>Name:</td><td><input type="text" name="name" value=<%= product.getName() %> required></td></tr>
	       			<tr><td>Price:</td><td><input type="number" step="0.01" name="price" value=<%= product.getPrice() %> required></td></tr>
	    			</table>
			        <button>Update</button>
			    </form>
     <%   		
    		}catch(Exception e){
    			out.print("Product Not found");
    		}
    	}
    %>
    <p><a href="BranchHome.jsp">Back to Home</a></p>
	
</body>
</html>