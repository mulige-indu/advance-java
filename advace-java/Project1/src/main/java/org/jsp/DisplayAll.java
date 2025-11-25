package org.jsp;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/displayAll")
public class DisplayAll extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		PrintWriter out=resp.getWriter();
		out.println("<html>");
		out.println("<body>");
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection =DriverManager.getConnection("jdbc:mysql://localhost:3306/hr?user=root&password=root");
			PreparedStatement statement =connection.prepareStatement("SELECT * FROM employee");
			ResultSet set=statement.executeQuery();
			while (set.next()) {
				int id=set.getInt(1);
				String name=set.getString(2);
				String email=set.getString(3);
				String password=set.getString(4);
				out.println("<form action='updateemployee' method='post'>");
				out.println("Id<input type='number' name='id' value="+id+">");
				out.println("Name<input type='text' name='name' value="+name+">");
				out.println("Email<input type='email' name='email' value="+email+">");
				out.println("Password<input type='password' name='password' value="+password+">");
				out.println("<button>Update</button>");
				out.println("</form>");
				out.println("<form action='deleteEmployee' method='post'>");	
				out.println("<input type='number' name='id' value="+id+">");
				out.println("<button>Delete</button>");
				out.println("</form>");
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
		out.println("</body>");
		out.println("</html>");
	}
}
