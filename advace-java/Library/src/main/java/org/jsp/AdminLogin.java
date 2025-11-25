package org.jsp;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/adminlogin")
public class AdminLogin extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		PrintWriter out= resp.getWriter();
		out.println("<html>");
		out.println("<body>");
		String email=req.getParameter("email");
		String password=req.getParameter("password");
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection =DriverManager.getConnection("jdbc:mysql://localhost:3306/library?user=root&password=root");
			PreparedStatement statement =connection.prepareStatement("SELECT *FROM admin WHERE email=?");
			statement.setString(1, email);
			ResultSet set=statement.executeQuery();
			if (set.next()) {
				String dbpassword =set.getString(6);
				if (password.equals(dbpassword)) {
					RequestDispatcher rd=req.getRequestDispatcher("adminhome");
					HttpSession session=req.getSession();
					session.setAttribute("id", set.getString(1));
					session.setAttribute("name", set.getString(2));
					session.setAttribute("email", set.getString(3));
					session.setAttribute("address", set.getString(4));
					session.setAttribute("contact", set.getString(5));
					session.setAttribute("password", set.getString(6));
					connection.close();
					rd.forward(req, resp);
				} else {
					RequestDispatcher rd=req.getRequestDispatcher("adminlogin.html");
					connection.close();
					out.println("<h4>wrong password</h4>");
					rd.include(req, resp);
				}
			} else {
				RequestDispatcher rd=req.getRequestDispatcher("adminlogin.html");
				connection.close();
				out.println("<h4>wrong email</h4>");
				rd.include(req, resp);
			}
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		out.println("</body>");
		out.println("</html>");
	}
}
