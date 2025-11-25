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

@WebServlet("/addbooks")
public class AddBooks extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		PrintWriter out=resp.getWriter();
		int bid=Integer.parseInt(req.getParameter("bid"));
		String bookname=req.getParameter("bookname");
		String author=req.getParameter("author");
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/library","root","root");
			PreparedStatement ps=connection.prepareStatement("INSERT INTO books VALUES (?,?,?)");
			ps.setInt(1, bid);
			ps.setString(2, bookname);
			ps.setString(3, author);
			int result=ps.executeUpdate();
			if (result ==1) {
				RequestDispatcher rd=req.getRequestDispatcher("adminhome");
				connection.close();
				rd.forward(req, resp);
			} else {
				RequestDispatcher rd=req.getRequestDispatcher("addbooks");
				out.println("<h1>Unable To Add Book</h1>");
				connection.close();
				rd.include(req, resp);
			}
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
