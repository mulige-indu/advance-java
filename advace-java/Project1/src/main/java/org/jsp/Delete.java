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
			Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/hr?user=root&password=root");
			PreparedStatement statement = connection.prepareStatement("DELETE FROM hr_info WHERE id=?");
			statement.setInt(1, id);
			int result = statement.executeUpdate();
			if(result == 1) {
				RequestDispatcher rd = req.getRequestDispatcher("signup.html");
				connection.close();
				rd.forward(req, resp);
			}else {
				RequestDispatcher rd = req.getRequestDispatcher("profile");
				connection.close();
				out.println("<h4>UnSuccessful</h4>");
				rd.include(req, resp);	
			}
		} catch (Exception e) {
			
			e.printStackTrace();
		} 
		out.println("</body>");
		out.println("</html>");
		
	}

}