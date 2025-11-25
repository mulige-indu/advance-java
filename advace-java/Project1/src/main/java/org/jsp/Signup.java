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
		String name=req.getParameter("name");
		String email=req.getParameter("email");
		String password=req.getParameter("password");
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			connection =DriverManager.getConnection("jdbc:mysql://localhost:3306/hr?user=root&password=root");
			PreparedStatement statement=connection.prepareStatement("INSERT INTO hr_info VALUES(?,?,?,?)");
			int id=getId();
			statement.setInt(1, id);
			setId(id);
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
	public int getId() {
		int id=0;
		try {
			PreparedStatement ps=connection.prepareStatement("SELECT * FROM hr_id");
			ResultSet set=ps.executeQuery();
			if (set.next()) {
				id =set.getInt(1);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return id;
	}
	public void setId(int id) {
		try {
			
			PreparedStatement ps=connection.prepareStatement("UPDATE hr_id SET id=? WHERE id=?");
			ps.setInt(1, id+1);
			ps.setInt(2, id);
			ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
}
