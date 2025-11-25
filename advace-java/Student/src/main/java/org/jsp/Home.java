package org.jsp;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/home")
public class Home extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession session =req.getSession();
		int id=(Integer) session.getAttribute("id");
		String name=(String) session.getAttribute("name");
		String email=(String) session.getAttribute("email");
		String password=(String) session.getAttribute("password");
		String address=(String) session.getAttribute("address");
		String contact=(String) session.getAttribute("contact");
		PrintWriter out =resp.getWriter();
				out.println("<html>");
				out.println("<body>");
				out.println("<br><br><br><br><br><br>");
				out.println("<table border=\"2px solid\" height=400px width=400px align=\"center\">");
				out.println("<tr>");
				out.println("<td>");
				out.println("<h5 align=\"right\"><a href='logout'>LogOut</a></h5>");
				out.println("<h1 align=\"center\">Hi........"+name+"</h1>");
				out.println("<h3 align=\"center\"><a href='profile'>Profile</a></h3>");
				out.println("<h3 align=\"center\"><a href='add.html'>Add Student</a></h3>");
				out.println("<h3 align=\"center\"><a href='deleteStudentById'>Delete Student By Id</a></h3>");
				out.println("<h3 align=\"center\"><a href='UpdateStudentById'>Update Student By Id</a></h3>");
				out.println("<h3 align=\"center\"><a href='displayAll'>Dispaly All Students</a></h3>");
				out.println("</td>");
				out.println("</tr>");
				out.println("</table>");
				out.println("</body>");
				out.println("</html>");
	}
}
