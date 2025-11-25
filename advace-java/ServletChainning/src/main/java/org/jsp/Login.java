package org.jsp;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Login extends HttpServlet{

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		PrintWriter out=resp.getWriter();
		out.println("<html>");
		out.println("<body>");
		String email =req.getParameter("email");
		String password =req.getParameter("password");
		if (email.equals("indu@gmail.com")) {
			if (password.equals("indu123")) {
				RequestDispatcher rd=req.getRequestDispatcher("home");
				rd.forward(req, resp);
			} else {
				RequestDispatcher rd=req.getRequestDispatcher("login.html");
				out.println("<h1>wrong password </h1>");
				rd.include(req, resp);
			}
		}
		else {
			RequestDispatcher rd=req.getRequestDispatcher("login.html");
			out.println("<h1>wrong email </h1>");
			rd.include(req, resp);
		}
		out.println("</body>");
		out.println("</html>");
	}
}
