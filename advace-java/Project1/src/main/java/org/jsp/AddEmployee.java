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
@WebServlet("/addemployee")
public class AddEmployee extends HttpServlet{

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		PrintWriter out=resp.getWriter();
		long id=Long.parseLong(req.getParameter("id"));
		String name = req.getParameter("name");
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        
        try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/hr?user=root&password=root");
		PreparedStatement ps= connection.prepareStatement("INSERT INTO employee VALUES (?,?,?,? )");
		     ps.setLong(1, id);
			 ps.setString(2, name);
             ps.setString(3, email);
             ps.setString(4, password);
 
            System.out.println("data saved");
            int result=ps.executeUpdate();
            if (result == 1) {
				 RequestDispatcher rd=req.getRequestDispatcher("home");
					connection.close();
					rd.forward(req, resp);
			} else {
				RequestDispatcher rd=req.getRequestDispatcher("home");
				out.println("<h1>Unsuccessful please try Again</h1>");
				connection.close();
				rd.include(req, resp);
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
