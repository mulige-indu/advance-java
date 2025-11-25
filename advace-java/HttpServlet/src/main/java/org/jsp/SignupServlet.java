package org.jsp;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class SignupServlet extends HttpServlet{
	private Connection connection;
	{
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			connection =DriverManager.getConnection("jdbc:mysql://localhost:3306/employee?user=root&password=root");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String name=req.getParameter("name");
		String email=req.getParameter("email");
		String password=req.getParameter("password");
		int id=getId();
		setId(id);
	}
	public void setId(int id) {
		try {
			PreparedStatement ps=connection.prepareStatement("UPDATE employee_id SET value=? ");
			ps.setInt(1, id+1);
			int Result =ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	public int getId() {
		try {
			PreparedStatement ps=connection.prepareStatement("SELECT * FROM employee_id");
			ResultSet set=ps.executeQuery();
			if (set.next()) {
				int id =set.getInt(1);
				return id;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return 0;
	}
}
