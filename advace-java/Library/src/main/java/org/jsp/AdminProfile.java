package org.jsp;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/adminprofile")
public class AdminProfile extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession session =req.getSession();
		
		String id=(String) session.getAttribute("id");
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
		out.println("<h1 align=\"center\">Profile</h1>");
		out.println("<form action='adminupdate' method='post' align='center'>");
		out.println("Name<input type='text' name='name' value="+name+"><br><br>");
		out.println("Email<input type='email' name='email' value="+email+"><br><br>");
		out.println("Address<input type='address' name='address' value="+address+"><br><br>");
		out.println("Contact<input type='contact' name='contact' value="+contact+"><br><br>");
		out.println("Password<input type='password' name='password' value="+password+"><br><br>");
		out.println("<button>Update</button>");
		out.println("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;");
		out.println("<button><a href=admindelete?id="+id+">Delete</a></button>");
		out.println("</form>");
		out.println("</td>");
		out.println("</tr>");
		out.println("</table>");
		out.println("</body>");
		out.println("</html>");
	}
}
