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
    <form action="cuslogin.jsp">
    <%! String emailError =null; %>
    <%! String passwordError =null; %>
      <label>Email</label>
      <input type="email" name="email" value="mindu@gmail.com"><br>
      <%
      emailError =(String) session.getAttribute("emailError");
      if (emailError != null){
    	  out.println("<h5>"+emailError+"</h5>");
    	  session.removeAttribute("emailError");
      }
      %>
      <label>Password</label>
      <input type="password" name="password" value="mindu123"><br>
      <%
      passwordError =(String) session.getAttribute("passwordError");
      if (passwordError != null){
    	  out.println("<h5>"+passwordError+"</h5>");
    	  session.removeAttribute("passwordError");
      }
      %>
      <button>Login</button>
    </form>
    
    <%
     String email = request.getParameter("email");
    String password = request.getParameter("password");
    if(email != null && password !=null && request.getMethod().equals("GET")){
       //out.println("<h1>"+email+"</h1>");
       String url ="jdbc:mysql://localhost:3306/ecommerce?user=root&password=root";
       Class.forName("com.mysql.cj.jdbc.Driver");
       Connection connection = DriverManager.getConnection(url);
       PreparedStatement statement = connection.prepareStatement("SELECT * FROM customer WHERE email=?");
        statement.setString(1, email);
       
       ResultSet set = statement.executeQuery();
       if(set.next()){
    	   if(set.getString("password").equals(password)){
    		   session.setAttribute("name",set.getString("name"));
    		   RequestDispatcher rd = request.getRequestDispatcher("home.jsp");
    		   rd.forward(request, response);
    	   }else{
    	  session.setAttribute("passwordError","wrong password");
    	   }
       }else{
    	  session.setAttribute("emailError","wrong email");
       }
    } 
    %>
</body>
</html>