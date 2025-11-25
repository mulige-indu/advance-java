package org.jsp;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/send")
public class Send extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		PrintWriter out=resp.getWriter();
		String name=req.getParameter("name");
		out.println("<html>");
		out.println("<body>");
		out.println("<h1>Hi "+name+"</h1>");
		out.println("<form action='send2' method='post'>");
		out.println("<button>Send");
		out.println("</button>");
		out.println("</form>");
		out.println("</body>");
		out.println("</html>");
	}
}
