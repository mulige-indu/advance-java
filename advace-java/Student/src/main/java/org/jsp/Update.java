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

@WebServlet("/update")
public class Update extends HttpServlet{
	Connection connection;
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession session=req.getSession();
		PrintWriter out=resp.getWriter();
		int id=(Integer) session.getAttribute("id");
		String name=(String) session.getAttribute("name");
		String email=(String) session.getAttribute("email");
		String password=(String) session.getAttribute("password");
		String address=(String) session.getAttribute("address");
		String contact=(String) session.getAttribute("contact");
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			connection =DriverManager.getConnection("jdbc:mysql://localhost:3306/school?user=root&password=root");
			PreparedStatement statement=connection.prepareStatement("UPDATE manager SET name=?,email=?,password=?,address=?,contact=? WHERE id=? ");
			statement.setString(1, name);
			statement.setString(2, email);
			statement.setString(3, address);
			statement.setString(4, contact);
			statement.setString(5, password);
			statement.setInt(6, id);
			statement.executeUpdate();
				RequestDispatcher rd=req.getRequestDispatcher("login.html");
				out.println("<h1>You have successfully Updated account, please log-in</h1>");
				connection.close();
				rd.include(req, resp);
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
}
