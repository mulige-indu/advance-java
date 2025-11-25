<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

		<a href="add.jsp">Addition</a>
		<a href="mul.jsp">Multiply</a>
		<a href="div.jsp">Divide</a><br>
		<h1>Subtract</h1>
	<form action="sub.jsp" method="post">
		Num1<input type="number" name="num1" value="20"><br>
	  	Num2<input type="number" name="num2" value="30"><br>
	  	<button>Add</button>
	</form>
	<%
	
		String num1=request.getParameter("num1");
		String num2=request.getParameter("num2");
		if(num1!=null && num2 !=null && request.getMethod().equals("POST")){
			int n1=Integer.parseInt(num1);
			int n2=Integer.parseInt(num2);
			int res=n1+-n2;
			RequestDispatcher rd=request.getRequestDispatcher("result.jsp?res="+res);
			rd.forward(request, response);
		}
	%>
</body>
</html>