package com.jsp;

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

public class Update extends GenericServlet{

	@Override
	public void service(ServletRequest req, ServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		PrintWriter out=resp.getWriter();
		out.println("<html>");
		out.println("<body>");
		
		String id=req.getParameter("id");
		if(id==null || id.isEmpty())
			throw new RuntimeException("ID Connect be Zero | 0");
		Connection connection=null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			connection =DriverManager.getConnection("jdbc:mysql://localhost:3306/employee?user=root&password=root");
			PreparedStatement statement =connection.prepareStatement("SELECT *FROM employee_info WHERE id=?");
			int eid=Integer.parseInt(id);
			statement.setInt(1, eid);
			ResultSet set=statement.executeQuery();
			if(set.next()) {
				String name=req.getParameter("name");
				name =(name ==null || name.isEmpty() ? set.getString(2) :name);
//				if(name==null || name.isEmpty()) {
//					name=set.getString(2);
//				}
//				else {
//					name=name;
//				}
				String email=req.getParameter("email");
				email =(email ==null || email.isEmpty() ? set.getString(3) :email);
//				if(email==null || email.isEmpty()) {
//					email=set.getString(2);
//				}
//				else {
//					email=email;
//				}
				String password=req.getParameter("email");
				password =(password ==null || password.isEmpty() ? set.getString(4) :password);
//				if(password==null || password.isEmpty()) {
//					password=set.getString(2);
//				}
//				else {
//					password=password;
//				}
				
				PreparedStatement ps=connection.prepareStatement("UPDATE employee_info SET name=? ,email =?, password=? WHERE id=?");
				ps.setString(1, name);
				ps.setString(2, email);
				ps.setString(3, password);
				ps.setInt(4, eid);
				int result=ps.executeUpdate();
				if(result==1) {
					out.print("<h1> Update Successful");
				} else {
					out.print("<h1> Update UnSuccessful");
				}
			} else {
				out.print("<h1> Employee Not Found");
			}
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		finally {
			try {
				if (connection!=null) {
					connection.close();
				}
			} catch (SQLException e2) {
				e2.printStackTrace();
			}
		}
		out.println("</body>");
		out.println("</html>");
	}

}
