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

@WebServlet("/updatebook")
public class UpdateBook extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String id= req.getParameter("bid");
		String bookname=req.getParameter("bookname");
		String author=req.getParameter("author");
		String status=req.getParameter("status");
		
		
		String msg="Book updated successfully";
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection c= DriverManager.getConnection("jdbc:mysql://localhost:3306/library","root","root");
			PreparedStatement ps= c.prepareStatement("select * from books where bid=?");
			ps.setString(1, id);
			ResultSet set=ps.executeQuery();
			PrintWriter pw=resp.getWriter();
			
			if(set.next()) {
				bookname= bookname==null||bookname.isEmpty() ?set.getString(2):bookname;
				author= author==null||author.isEmpty() ?set.getString(3):author;
				status= status==null||status.isEmpty() ?set.getString(4):status;
				
				
				ps= c.prepareStatement("update books set bookname=?, authour=?, status=?  where id=?");
				ps.setString(1, bookname);
				ps.setString(2, author);
				ps.setString(3, status);
				ps.setString(4, id);

				ps.executeUpdate();
				
				RequestDispatcher rd = req.getRequestDispatcher("adminhome");
				req.setAttribute("msg", msg);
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
