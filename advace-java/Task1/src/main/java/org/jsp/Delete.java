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
@WebServlet("/delete")
public class Delete extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		PrintWriter out = resp.getWriter();
		out.println("<html>");
		out.println("<body>");
		int id = Integer.parseInt(req.getParameter("id"));
				
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/task?user=root&password=root");
			PreparedStatement statement = connection.prepareStatement("DELETE FROM task_info WHERE id=?");
			System.out.println(id);
			statement.setInt(1, id);
			statement.executeUpdate();
			RequestDispatcher rd=req.getRequestDispatcher("signup.html");
			rd.include(req, resp);
		} catch (Exception e) {
			
			e.printStackTrace();
		} 
		out.println("</body>");
		out.println("</html>");
		
	}

}