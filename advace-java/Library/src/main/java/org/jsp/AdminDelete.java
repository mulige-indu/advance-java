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

@WebServlet("/admindelete")
public class AdminDelete extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String id=req.getParameter("id");
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection c= DriverManager.getConnection("jdbc:mysql://localhost:3306/library","root","root");
			PreparedStatement ps= c.prepareStatement("delete from admin where id=?");
			ps.setString(1, id);
			ps.executeUpdate();
			

			PrintWriter pw=resp.getWriter();
			
			RequestDispatcher rd = req.getRequestDispatcher("adminsignup.html");
			pw.print("<html>"
					+ "<body>"
					+ "<h1>You have successfully deleted account, If you want to create signup</h1>"
					+ "</body>"
					+ "</html>");
			rd.include(req, resp);

			
			

		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
