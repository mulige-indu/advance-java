package org.jsp;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;

public class Update extends GenericServlet{

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		// TODO Auto-generated method stub
		long id=Long.parseLong(req.getParameter("id"));
		String name = req.getParameter("name");
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        
        try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/employee?user=root&password=root");
		PreparedStatement ps= connection.prepareStatement("UPDATE employee_info SET name=? ,email =? ,password=? WHERE id=?");
		     
			 ps.setString(2, name);
             ps.setString(3, email);
             ps.setString(4, password);
             ps.executeUpdate();
            System.out.println("data saved");
             
	             
       
			 
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
