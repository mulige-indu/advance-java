<%@page import="org.jsp.dto.Branch"%>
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
<section style="height: 600px;display: flex;justify-content: center;align-items: center;">
	<div style="padding: 20px ;height: 300px; border: 2px solid;width: 400px;gap:20px ;display: flex;justify-content: center;align-items: center;flex-direction: column; ">
	 <h2>Add New Product</h2>
    <form action="BranchAddProduct.jsp" method="post">
        <table>
            <tr><td>Name:</td><td><input type="text" name="name" required></td></tr>
            <tr><td>Price:</td><td><input type="number" step="0.01" name="price" required></td></tr>
            <tr><td colspan="2"><input type="submit" value="Add Product"></td></tr>
        </table>
    </form>

    <p><a href="BranchHome.jsp">Back to Home</a></p>
    <%
    	String name=request.getParameter("name");
    	String price=request.getParameter("price");
    	Branch branch=(Branch)session.getAttribute("branch");
    	if(branch != null && name!=null && price != null && request.getMethod().equals("POST")){
    		double price1= Double.parseDouble(price);
    		try{
	    		BranchDao dao=BranchDao.getBranchDao();
	    		
    			Product product= new Product();
    			product.setName(name);
    			product.setPrice(price1);
    			product.setBranch(branch);
    			
    			dao.saveProduct(product);
    			
    			out.print("Product Added");
    		}catch(Exception e){
    			out.print(e.getMessage());
    		}
    	}
    
    %>
    </div>
    </section>
</body>
</html>