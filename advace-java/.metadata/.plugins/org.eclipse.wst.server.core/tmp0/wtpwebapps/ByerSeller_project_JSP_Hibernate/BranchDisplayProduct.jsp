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
	<form action="BranchDisplayProduct.jsp" method="post">
        <h3>Enter Product Name to Display:</h3>
        <input type="text" name="name" required>
        <button>display</button>
    </form>
	 <%
    	String name=request.getParameter("name");
    	if(name!=null && request.getMethod().equals("POST")){
    		try{
    			BranchDao branchDao=BranchDao.getBranchDao();
        		Product product= branchDao.fetchProduct(name.toLowerCase());
        		 product.getName();
     %>
     			
   				<table border="1" cellpadding="5">
        		<tr><td>ID:</td><td><%= product.getId() %></td></tr>
        		<tr><td>Name:</td><td><%= product.getName() %></td></tr>
       			<tr><td>Price:</td><td><%= product.getPrice() %></td></tr>
    			</table>
     <%   		
    		}catch(Exception e){
    			out.print("Product Not found");
    		}
    	}
    %>
    <p><a href="BranchHome.jsp">Back to Home</a></p>
</body>
</html>