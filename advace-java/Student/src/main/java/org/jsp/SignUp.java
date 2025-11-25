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
@WebServlet("/signup")
public class SignUp extends HttpServlet{
	Connection connection;
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String name=req.getParameter("name");
		String email=req.getParameter("email");
		String address=req.getParameter("address");
		String contact=req.getParameter("contact");
		String password=req.getParameter("password");
		PrintWriter pw = resp.getWriter();

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/school", "root", "root");

			int id = 1;
			PreparedStatement ps = c.prepareStatement("select max(id) from manager");
			ResultSet set = ps.executeQuery();
			if (set.next()) {
				id = set.getInt(1) + 1;
			}

			ps = c.prepareStatement("select * from manager where email=?");
			ps.setString(1, email);
			set = ps.executeQuery();
			if (set.next()) {
				RequestDispatcher rd = req.getRequestDispatcher("signup.html");
				pw.print("<html>" 
						+ "<body>" 
						+ "<h1>Email already exist, enter new email</h1>" 
						+ "</body>" 
						+ "</html>");
				rd.forward(req, resp);
			}else {
				ps = c.prepareStatement("insert into manager values(?,?,?,?,?,?)");
				ps.setInt(1, id);
				ps.setString(2, name);
				ps.setString(3, email);
				ps.setString(4, address);
				ps.setString(5, contact);
				ps.setString(6, password);
				
				int res=ps.executeUpdate();
				if(res==1) {
					RequestDispatcher rd = req.getRequestDispatcher("login.html");
					pw.print("<html>" 
							+ "<body>" 
							+ "<h1>Your account successfully created</h1>" 
							+ "</body>" 
							+ "</html>");
					rd.include(req, resp);
				}else {
					RequestDispatcher rd = req.getRequestDispatcher("login.html");
					pw.print("<html>" 
							+ "<body>" 
							+ "<h1>Something went wrong retry again</h1>" 
							+ "</body>" 
							+ "</html>");
					rd.include(req, resp);
				}
			}
			
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}
}
