package org.jsp;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/updateEmployee")
public class UpdateEmployee extends HttpServlet{
	Connection connection;
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		PrintWriter out=resp.getWriter();
		out.println("<html>");
		out.println("<body>");
		
		HttpSession session =req.getSession();
		
		int id=(Integer) session.getAttribute("id");
		String name=(String) session.getAttribute("name");
		String email=(String) session.getAttribute("email");
		String password=(String) session.getAttribute("password");
		out.println("<form action='updateEBI' method='get'>");
		out.println("Id<input type='number' name='id' value="+id+"><br>");
		out.println("Name<input type='text' name='name' value="+name+"><br>");
		out.println("Email<input type='email' name='email' value="+email+"><br>");
		out.println("Password<input type='password' name='password' value="+password+"><br>");
		out.println("<button>Update</button>");
		out.println("</form>");
		out.println("</body>");
		out.println("</html>");
	}
}
