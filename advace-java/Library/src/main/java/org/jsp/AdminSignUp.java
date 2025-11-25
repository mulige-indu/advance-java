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
@WebServlet("/adminsignup")
public class AdminSignUp extends HttpServlet{
	Connection connection;
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String name=req.getParameter("name");
		String email=req.getParameter("email");
		String address=req.getParameter("address");
		long contact=Long.parseLong(req.getParameter("contact"));
		String password=req.getParameter("password");
		
		PrintWriter pw=resp.getWriter();
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/library","root","root");
			
			int id=getId();
			String lib_id="ADM"+id;
			
			PreparedStatement ps=connection.prepareStatement("Select * from admin where email=?");
			ps.setString(1, email);
			ResultSet set=ps.executeQuery();
			if(set.next()) {
				RequestDispatcher rd= req.getRequestDispatcher("LibSignup.html");
				pw.print("<html>"
						+ "<body>"
						+ "<h1>Mail already exist, enter new mail</h1>"
						+ "</body>"
						+ "</html>");
				rd.include(req, resp);
			}else {
				setId(id);
				ps=connection.prepareStatement("insert into admin values(?,?,?,?,?,?)");
				ps.setString(1, lib_id);
				ps.setString(2, name);
				ps.setString(3, email);
				ps.setString(4, address);
				ps.setLong(5, contact);
				ps.setString(6, password);
				
				ps.executeUpdate();
				RequestDispatcher rd= req.getRequestDispatcher("admin.html");
				pw.print("<html>"
						+ "<body>"
						+ "<h1>Admin Created successfully</h1>"
						+ "</body>"
						+ "</html>");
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
	
	public int getId() {
		int id=0;
		try {
			PreparedStatement ps= connection.prepareStatement("select * from id_tab");
			ResultSet set=ps.executeQuery();
			set.next();
			id=set.getInt(1);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return id;
		
	}
	
	public void setId(int id) {
		
		try {
			PreparedStatement ps=connection.prepareStatement("Update id_tab set lib_id=? where lib_id=?");
			ps.setInt(1,id+1);
			ps.setInt(2,id);
			ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

}
