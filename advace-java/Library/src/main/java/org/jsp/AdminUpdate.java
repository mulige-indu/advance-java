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

@WebServlet("/adminupdate")
public class AdminUpdate extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String id= req.getParameter("id");
		String name=req.getParameter("name");
		String email=req.getParameter("email");
		String address=req.getParameter("address");
		
		long contact=0;
		try {
			contact=Long.parseLong(req.getParameter("contact"));
		}catch(Exception e){
			contact=0;
		}
		
		String password=req.getParameter("password");
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection c= DriverManager.getConnection("jdbc:mysql://localhost:3306/library","root","root");
			PreparedStatement ps= c.prepareStatement("select * from admin where id=?");
			ps.setString(1, id);
			ResultSet set=ps.executeQuery();
			set.next();
			
			
			name= name==null||name.isEmpty() ?set.getString(2):name;
			email= email==null||email.isEmpty() ?set.getString(3):email;
			address= address==null||address.isEmpty() ?set.getString(4):address;
			contact= contact==0 ?set.getLong(5):contact;
			password= password==null||password.isEmpty() ?set.getString(6):password;
			
			ps= c.prepareStatement("update admin set name=?, email=?, address=?, contact=?, password=? where id=?");
			ps.setString(1, name);
			ps.setString(2, email);
			ps.setString(3, address);
			ps.setLong(4, contact);
			ps.setString(5, password);
			ps.setString(6, id);
			
			ps.executeUpdate();
			
			PrintWriter pw=resp.getWriter();
			
			RequestDispatcher rd = req.getRequestDispatcher("adminlogin.html");
			pw.print("<html>"
					+ "<body>"
					+ "<h1>You have successfully Updated account, please log-in</h1>"
					+ "</body>"
					+ "</html>");
			rd.include(req, resp);
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
