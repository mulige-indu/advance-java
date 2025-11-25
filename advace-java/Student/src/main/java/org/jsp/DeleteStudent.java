package org.jsp;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/DeleteStudent")
public class DeleteStudent extends HttpServlet{
	Connection connection;
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		PrintWriter out =resp.getWriter();
		out.println("<html>");
		out.println("<body>");
		String id=req.getParameter("id");
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			connection =DriverManager.getConnection("jdbc:mysql://localhost:3306/school?user=root&password=root");
			PreparedStatement statement=connection.prepareStatement("Delete from student where stu_id=?");
			statement.setString(1, id);
			
			int result=statement.executeUpdate();
			if (result ==1) {
				RequestDispatcher rd=req.getRequestDispatcher("home");
				connection.close();
				rd.forward(req, resp);
			} else {
				RequestDispatcher rd=req.getRequestDispatcher("home");
				out.println("<h1>Student Not Found To Delete</h1>");
				rd.forward(req, resp);
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
		out.println("</body>");
		out.println("</html>");
	}
}
