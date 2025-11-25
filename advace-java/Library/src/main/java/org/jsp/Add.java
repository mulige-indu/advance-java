package org.jsp;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/add")
public class Add extends HttpServlet{
		@Override
		protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
			PrintWriter out=resp.getWriter();
			out.println("<html>");
			out.println("<body>");
			out.println("<br><br><br><br><br><br>");
			out.println("<table border=\"2px solid\" height=400px width=400px align=\"center\">");
			out.println("<tr>");
			out.println("<td>");
			out.println("<form action='addbooks' method='post' align='center'>");
			out.println("Bid<input type='number' name='bid' ><br><br><br>");
			out.println("bookname<input type='text' name='bookname' ><br><br><br>");
			out.println("author<input type='text' name='author' ><br><br>");
			out.println("<button>Add</button>");
			out.println("</form>");
			out.println("</td>");
			out.println("</tr>");
			out.println("</table>");
			out.println("</body>");
			out.println("</html>");
		}
}
