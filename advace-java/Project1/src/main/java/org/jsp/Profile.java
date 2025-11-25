package org.jsp;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/profile")
public class Profile extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession session =req.getSession();
		
		int id=(Integer) session.getAttribute("id");
		String name=(String) session.getAttribute("name");
		String email=(String) session.getAttribute("email");
		String password=(String) session.getAttribute("password");
		
		PrintWriter out =resp.getWriter();
		out.println("<html>");
		out.println("<body>");
		out.println("<form action='update' method='post'>");
		out.println("Id<input type='number' name='id' value="+id+"><br>");
		out.println("Name<input type='text' name='name' value="+name+"><br>");
		out.println("Email<input type='email' name='email' value="+email+"><br>");
		out.println("Password<input type='password' name='password' value="+password+"><br>");
		out.println("<button>Update</button>");
		out.println("</form>");
		out.println("<button><a href=delete?id="+id+">Delete</a></button>");
		out.println("</body>");
		out.println("</html>");
	}
}
