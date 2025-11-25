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

@WebServlet("/deletebook")
public class DeleteBook extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String bid=req.getParameter("bid");
		PrintWriter pw=resp.getWriter();
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/library","root","root");
			PreparedStatement ps=c.prepareStatement("Delete from books where bid=?");
			ps.setString(1, bid);
			int res = ps.executeUpdate();
			if(res==1) {
				RequestDispatcher rd= req.getRequestDispatcher("adminhome");
				req.setAttribute("msg", "Book removed successfully !");
				rd.forward(req, resp);
			}else {
				RequestDispatcher rd= req.getRequestDispatcher("adminhome");
				req.setAttribute("msg", "Server issue try again");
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

}
