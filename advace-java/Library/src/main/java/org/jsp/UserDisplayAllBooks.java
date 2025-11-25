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

@WebServlet("/userdiaplaybooks")
public class UserDisplayAllBooks extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession session = req.getSession();
		String cus_id= (String) session.getAttribute("id");
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection c= DriverManager.getConnection("jdbc:mysql://localhost:3306/library","root","root");
			PreparedStatement ps=c.prepareStatement("Select * from books where status='Active'");
			ResultSet set= ps.executeQuery();
			
			PrintWriter pw=resp.getWriter();
			pw.print("<html><head> <style> th,td{text-align: center;}</style> </head> <body>");
					
					
			pw.print("<caption>Available Books</caption>"
					+ "<table border='2px solid' width='1000px' >"
					+ "<thead> <tr> <th>ID</th> <th>Name</th> <th>Author</th> <th>Status</th> </tr> </thead>");
					
			
			while(set.next()) {
				String bid=set.getString(1);
				String bookname=set.getString(2);
				String author=set.getString(3);
				String status=set.getString(4);
				pw.print("<tr>"
						+ "<td>"+bid+"</td>"
						+ "<td>"+bookname+"</td>"
						+ "<td>"+author+"</td>"
						+ "<td>"
						+ "<form action='cusbarrow' method='post'>"
						+ "<input type='hidden' name='bid' value='"+bid+"' >"
						+ "<input type='hidden' name='cus_id' value='"+cus_id+"' >"
						+ "<button>Barrow</button>"
						+ "</form>"
						+ "</td>"
						+ "</tr>");
				
			}
			pw.print("</table>");
			pw.print("</body>"
					+ "</html>");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
}
