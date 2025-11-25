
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

	@WebServlet("/updateEBI")
	public class UpdateEBI extends HttpServlet{
		Connection connection;
		@Override
		protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
			HttpSession session=req.getSession();
			int id=(Integer) session.getAttribute("id");
			PrintWriter out=resp.getWriter();
			String name=req.getParameter("name");
			String email=req.getParameter("email");
			String password=req.getParameter("password");
			try {
				Class.forName("com.mysql.cj.jdbc.Driver");
				connection =DriverManager.getConnection("jdbc:mysql://localhost:3306/hr?user=root&password=root");
				PreparedStatement statement=connection.prepareStatement("UPDATE employee SET name=?,email=?,password=? WHERE id=? ");
				statement.setString(1, name);
				statement.setString(2, email);
				statement.setString(3, password);
				statement.setInt(4, id);
				
				int result=statement.executeUpdate();
				if (result ==1) {
					session.setAttribute("name", name);
					session.setAttribute("email", email);
					session.setAttribute("password", password);
					RequestDispatcher rd=req.getRequestDispatcher("login.html");
					connection.close();
					rd.forward(req, resp);
				} else {
					RequestDispatcher rd=req.getRequestDispatcher("home");
					out.println("<h1>Unsuccessful please try Again");
					connection.close();
					rd.include(req, resp);
				}
			} catch (ClassNotFoundException | SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

		}
	}

