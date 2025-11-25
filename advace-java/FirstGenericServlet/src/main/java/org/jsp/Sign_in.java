package org.jsp;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;

public class Sign_in extends GenericServlet{

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String name=req.getParameter("name");
		String email=req.getParameter("email");
		String password=req.getParameter("password");
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/employee?user=root&password=root");
			PreparedStatement ps=connection.prepareStatement("SELECT * FROM employee_info WHERE email=?");
			ps.setString(1, email);
			
			ResultSet set=ps.executeQuery();
			PrintWriter pw=res.getWriter();
            if(set.next()) {
				if (set.getString(4).equals(password)) {
					int id =set.getInt(1);
					String dbName =set.getString(2);
					String dbEmail =set.getString(3);
					String dbPassword =set.getString(4);
					pw.println("<html>");
					pw.println("<body>");
					pw.println("<h1>Id : " +id+"<h1>");
					pw.println("<h1>Name : " +dbName+"<h1>");
					pw.println("<h1>Email : " +dbEmail+"<h1>");
					pw.println("<h1>Password : " +dbPassword+"<h1>");
					pw.println("</body>");
					pw.println("</html>");
				} else {
					System.out.println("wrong password");
				}
			}
			else {
				System.out.println("wrong email");
			}
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
}
