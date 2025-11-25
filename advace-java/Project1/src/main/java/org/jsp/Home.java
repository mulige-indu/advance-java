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
		
		PrintWriter out =resp.getWriter();
		out.println("<html>");
		out.println("<body>");
		out.println("<h1>Hi........"+name+"</h1>");
		out.println("<a href='profile'>Profile</a>");
		out.println("<br>");
		out.println("<br>");
		out.println("<br>");
		out.println("<a href='add'>Add Employee</a>");
		out.println("<br>");
		out.println("<br>");
		out.println("<br>");
		out.println("<a href='deleteEmployeeById'>Delete Employee By Id</a>");
		out.println("<br>");
		out.println("<br>");
		out.println("<br>");
		out.println("<a href='updateEmployeeById'>Update Employee By Id</a>");
		out.println("<br>");
		out.println("<br>");
		out.println("<br>");
		out.println("<a href='displayAll'>Dispaly All Employees</a>");
		out.println("</body>");
		out.println("</html>");
	}
}
