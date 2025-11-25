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
public class Signup extends HttpServlet{
	Connection connection;
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		PrintWriter out=resp.getWriter();
		int id=Integer.parseInt(req.getParameter("id"));
		String name=req.getParameter("name");
		String email=req.getParameter("email");
		String password=req.getParameter("password");
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			connection =DriverManager.getConnection("jdbc:mysql://localhost:3306/task?user=root&password=root");
			PreparedStatement statement=connection.prepareStatement("INSERT INTO task_info VALUES(?,?,?,?)");
			statement.setInt(1, id);
			statement.setString(2, name); 
			statement.setString(3, email); 
			statement.setString(4, password); 
			 int result=statement.executeUpdate();
			 if (result == 1) {
				 RequestDispatcher rd=req.getRequestDispatcher("login.html");
					connection.close();
					rd.forward(req, resp);
			} else {
				RequestDispatcher rd=req.getRequestDispatcher("signup.html");
				out.println("<h1>Unsuccessful please try Again</h1>");
				connection.close();
				rd.include(req, resp);
			}
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}	
	}
}