package org.jsp;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/displayallbooks")
public class DisplayAllBooks extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection c= DriverManager.getConnection("jdbc:mysql://localhost:3306/library","root","root");
			PreparedStatement ps=c.prepareStatement("Select * from books where status='Active'");
			ResultSet set= ps.executeQuery();
			
			PrintWriter pw=resp.getWriter();
			pw.print("<html><head> <style> th,td{text-align: center;}</style> </head> <body>");
					
					
			pw.print("<caption>Unbarrowed Books</caption>"
					+ "<table border='2px solid' width='1000px' >"
					+ "<thead> <tr> <th>ID</th> <th>Name</th> <th>Author</th> <th>Status</th> <th>Remove</th> </tr> </thead>");
					
			
			while(set.next()) {
				String bid=set.getString(1);
				String name=set.getString(2);
				String author=set.getString(3);
				String status=set.getString(4);
				pw.print("<tr>"
						+ "<td>"+bid+"</td>"
						+ "<td>"+name+"</td>"
						+ "<td>"+author+"</td>"
						+ "<td>"+status+"</td>"
						+ "<td>"
						+ "<form action='removebook' method='post'>"
						+ "<input type='hidden' name='id' value='"+bid+"' >"
						+ "<button>Remove</button>"
						+ "</form>"
						+ "</td>"
						+ "</tr>");
				
			}
			pw.print("</table>");
			
			 ps=c.prepareStatement("Select * from books where status!='Active'");
			 set= ps.executeQuery();

			 
			
			pw.print("<caption>Barrowed Books</caption>"
					+ "<table border='2px solid' width='1000px' >"
					+ "<thead> <tr> <th>ID</th> <th>Name</th> <th>Author</th> <th>Status</th> </tr> </thead>");
			
			
			while(set.next()) {
				String bid=set.getString(1);
				String name=set.getString(2);
				String author=set.getString(3);
				String status=set.getString(4);
				pw.print("<tr>"
						+ "<td>"+bid+"</td>"
						+ "<td>"+name+"</td>"
						+ "<td>"+author+"</td>"
						+ "<td>"
						+ "<form action='barrowerdetails' method='post'>"
						+ "<input type='hidden' name='cus_id' value='"+status+"' >"
						+ "<button>"+status+"</button>"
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
