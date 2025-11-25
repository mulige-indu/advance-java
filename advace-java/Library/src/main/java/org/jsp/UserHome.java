package org.jsp;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/userhome")
public class UserHome extends HttpServlet{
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
				out.println("<h3 align=\"center\"><a href='userprofile'>Profile</a></h3>");
				out.println("<h3 align=\"center\"><a href='displayAll'>Dispaly All Books</a></h3>");
				out.println("<h3 align=\"center\"><a href='return'>Return Book</a></h3>");
				out.println("<h3 align=\"center\"><a href='displayAllBorrowed'>Dispaly All Books Borrowed</a></h3>");
				out.println("</td>");
				out.println("</tr>");
				out.println("</table>");
				out.println("</body>");
				out.println("</html>");
	}
}
