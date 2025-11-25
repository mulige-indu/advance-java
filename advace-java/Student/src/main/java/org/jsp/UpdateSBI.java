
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
	import javax.servlet.http.HttpSession;

	@WebServlet("/updateSBI")
	public class UpdateSBI extends HttpServlet{
		Connection connection;
		@Override
		protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

			String id=req.getParameter("id");
			String name=req.getParameter("name");
			String email=req.getParameter("email");
			String address=req.getParameter("address");
			String contact=req.getParameter("contact");
			String password=req.getParameter("password");
			String total_sub=req.getParameter("total_sub");
			String std=req.getParameter("std");
			try {
				Class.forName("com.mysql.cj.jdbc.Driver");
				Connection c= DriverManager.getConnection("jdbc:mysql://localhost:3306/school","root","root");
				PreparedStatement ps= c.prepareStatement("select * from student where stu_id=?");
				ps.setString(1, id);
				ResultSet set=ps.executeQuery();
				if(set.next()) {
					name= name==null||name.isEmpty() ?set.getString(2):name;
					email= email==null||email.isEmpty() ?set.getString(3):email;
					address= address==null||address.isEmpty() ?set.getString(4):address;
					contact= contact==null ?set.getString(5):contact;
					password= password==null||password.isEmpty() ?set.getString(6):password;
					total_sub= total_sub==null ?set.getString(7):total_sub;
					std= std==null ?set.getString(8):std;
					ps= c.prepareStatement("update student set name=?, email=?,address=?, contact=?,password=?,total_subjects=?, std=? where stu_id=?");
					ps.setString(1, name);
					ps.setString(2, email);
					ps.setString(3, address);
					ps.setString(4, contact);
					ps.setString(5, password);
					ps.setString(6, total_sub);
					ps.setString(7, std);
					ps.setString(8, id);
					ps.executeUpdate();
					
					RequestDispatcher rd = req.getRequestDispatcher("home");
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

