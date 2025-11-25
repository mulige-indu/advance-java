<%@page import="java.sql.ResultSet"%>
<%@page import="java.sql.PreparedStatement"%>
<%@page import="java.sql.DriverManager"%>
<%@page import="java.sql.Connection"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
 <% String Error =(String) session.getAttribute("Error");
    if (Error != null)
	  out.println("<h5>"+Error+"</h5>");
	 %>
    <form action="login.jsp" method="post">
      <label>Email</label>
      <input type="email" name="email" value="indu@gmail.com"><br>
      <label>Password</label>
      <input type="password" name="password" value="indu123"><br>
      <button>Login</button>
    </form>
    <%
     String email = request.getParameter("email");
    String password = request.getParameter("password");
    if(email != null && password !=null && request.getMethod().equals("POST")){
       //out.println("<h1>"+email+"</h1>");
       String url ="jdbc:mysql://localhost:3306/employee?user=root&password=root";
       Class.forName("com.mysql.cj.jdbc.Driver");
       Connection connection = DriverManager.getConnection(url);
       PreparedStatement statement = connection.prepareStatement("SELECT * FROM employee_info WHERE email=?");
        statement.setString(1, email);
       ResultSet set = statement.executeQuery();
       if(set.next()){
    	   if(set.getString("password").equals(password)){
    		   session.setAttribute("name",set.getString("name"));
    		   session.setAttribute("email",set.getString("email"));
    		   session.setAttribute("password",set.getString("password"));
    		   session.setAttribute("id",set.getInt("id"));
    		   connection.close();
    		   response.sendRedirect("home.jsp");
    	   }else{
    	  session.setAttribute("Error","wrong password");
    	  response.sendRedirect("login.jsp");
    	   }
       }else{
    	  session.setAttribute("Error","wrong email");
    	  response.sendRedirect("login.jsp");
       }
    } 
    %>
</body>
</html>