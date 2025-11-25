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
@WebServlet("/addstudent")
public class AddStudent extends HttpServlet{
	Connection connection;
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String name=req.getParameter("name");
		String email=req.getParameter("email");
		String address=req.getParameter("address");
		String contact=req.getParameter("contact");
		String password=req.getParameter("password");
		int subjects=Integer.parseInt(req.getParameter("total_sub"));
		int std = Integer.parseInt(req.getParameter("std"));
		
		String col = null;
		switch(std) {
			case 1:col="c1"; break;
			case 2:col="c2"; break;
			case 3:col="c3"; break;
			case 4:col="c4"; break;
			case 5:col="c5"; break;
			case 6:col="c6"; break;
			case 7:col="c7"; break;
			case 8:col="c8"; break;
			case 9:col="c9"; break;
			case 10:col="c10"; break;
		}
		
		PrintWriter pw=resp.getWriter();
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/school","root","root");
			
			int id=getId(col);
			String stu_id="in"+id;
			
			PreparedStatement ps=connection.prepareStatement("Select * from student where email=?");
			ps.setString(1, email);
			ResultSet set=ps.executeQuery();
			if(set.next()) {
				RequestDispatcher rd= req.getRequestDispatcher("add.html");
				pw.print("<html>"
						+ "<body>"
						+ "<h1>Mail already exist, enter new mail</h1>"
						+ "</body>"
						+ "</html>");
				rd.include(req, resp);
			}else {
				setId(col,id);
				ps=connection.prepareStatement("insert into student values(?,?,?,?,?,?,?,?)");
				ps.setString(1, stu_id);
				ps.setString(2, name);
				ps.setString(3, email);
				ps.setString(4, address);
				ps.setString(5, contact);
				ps.setString(6, password);
				ps.setInt(7, subjects);
				ps.setInt(8, std);
				
				ps.executeUpdate();
				RequestDispatcher rd=req.getRequestDispatcher("home");
				rd.forward(req, resp);
				
			}
			
			
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
	
	public int getId(String col) {
		int id=0;
		try {
			PreparedStatement ps= connection.prepareStatement("select * from classes");
			ResultSet set=ps.executeQuery();
			set.next();
			id=set.getInt(col);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return id;
		
	}
	
	public void setId(String col, int id) {
		
		try {
			PreparedStatement ps=connection.prepareStatement("Update classes set "+col+"=? where "+col+"=?");
			ps.setInt(1,id+1);
			ps.setInt(2,id);
			ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

}
