package org.jsp;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/adminhome")
public class AdminHome extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession session =req.getSession();
		String name=(String) session.getAttribute("name");
		PrintWriter out =resp.getWriter();
				out.println("<html>");
				out.println("<body>");
				out.println("<br><br><br><br><br><br>");
				out.println("<table border=\"2px solid\" height=400px width=400px align=\"center\">");
				out.println("<tr>");
				out.println("<td>");
				out.println("<h5 align=\"right\"><a href='logout'>LogOut</a></h5>");
				out.println("<h1 align=\"center\">Hi........"+name+"</h1>");
				out.println("<h3 align=\"center\"><a href='adminprofile'>Profile</a></h3>");
				out.println("<h3 align=\"center\"><a href='add'>Add Books</a></h3>");
				out.println("<h3 align=\"center\"><a href='displaybookbyid'>Display Books By Id</a></h3>");
				out.println("<h3 align=\"center\"><a href='Removebooks'>Remove books</a></h3>");
				out.println("<h3 align=\"center\"><a href='displayallbooks'>Dispaly All Books</a></h3>");
				out.println("<h3 align=\"center\"><a href='updatebyid'>Update Book</a></h3>");
				out.println("</td>");
				out.println("</tr>");
				out.println("</table>");
				out.println("</body>");
				out.println("</html>");
	}
}
