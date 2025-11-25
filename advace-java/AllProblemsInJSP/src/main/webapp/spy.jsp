<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<form action="spy.jsp" method="post">
		Number<input type="number" name="num" value="20"><br>
	  	<button>Spy</button>
	</form>
	<%
		String num=request.getParameter("num");
	if(num!=null && request.getMethod().equals("POST")){
		
			int n=Integer.parseInt(num);
				System.out.println(n);
			int sum=0,pro=1,t=n;
			while (n!=0){
				int d=n%10;
				sum+=d;
				pro*=d;
				n/=10;
			}
			if(sum==pro){
			RequestDispatcher rd=request.getRequestDispatcher("result.jsp?res="+t);
			rd.forward(request, response);
			}
		
	}
	%>
</body>
</html>