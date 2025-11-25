<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<form action="prime.jsp" method="post">
		Number<input type="number" name="num" value="20"><br>
	  	<button>Prime</button>
	</form>
	<%
		String num=request.getParameter("num");
	if(num!=null && request.getMethod().equals("POST")){
			int n=Integer.parseInt(num);
			for(int i=1;i<=n/2;i++){
				int c=0;
				if(i%n==0){
					c++;
					break;
				}
			if(c==0){
			RequestDispatcher rd=request.getRequestDispatcher("result.jsp?res="+i);
			rd.forward(request, response);
			}
		}
	}
	%>
</body>
</html>