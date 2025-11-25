package org.jsp;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/add")
public class Add extends HttpServlet{

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int num1=Integer.parseInt(req.getParameter("num1"));
		int num2=Integer.parseInt(req.getParameter("num2"));
		
		int res=num1+num2;
		
//		RequestDispatcher rd=req.getRequestDispatcher("result?res="+res);
//		rd.forward(req, resp);
		
		PrintWriter out=resp.getWriter();
		out.println("<html>");
		out.println("<body>");
		out.println("<form action='result' method='post'>");
		out.println("<input type='number' name='res' value=" +res + " hidden>");
		out.println("<button> Click To See Result");
		out.println("</button>");
		out.println("</form>");
		out.println("</body>");
		out.println("</html>");
	}
}
