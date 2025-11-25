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

@WebServlet("/updatebyid")
public class UpdateById extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String bid=req.getParameter("bid");
		PrintWriter pw=resp.getWriter();
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/library","root","root");
			PreparedStatement ps=c.prepareStatement("select * from books where bid=?");
			ps.setString(1, bid);
			ResultSet set=ps.executeQuery();
			if(set.next()) {
				String bookname=set.getString(2);
				String author=set.getString(3);
				String status=set.getString(4);
				
				pw.print("<html>"
						+ "<body>"
						+ "<fieldset>"
						+ "<legend>Update Book Form</legend>"
						+ "<form action='updatebook' method='post'>"
						+ "<table>"
						+ "<tr>"
						+ "<td> <label for='id'>Student ID </label></td>"
						+ "<td> <input type='hidden'  name='id' value='"+bid+"'  ><input type='text'  name='id' value='"+bid+"' disabled ></td>"
						+ "</tr>"
						
						+ "<tr>"
						+ "<td> <label for='name'>Name </label></td>"
						+ "<td> <input type='text' id='name' name='name' value='"+bookname+"' > </td>"
						+ "</tr>"
						
						+ "<tr>"
						+ "<td> <label for='author'>Author </label></td>"
						+ "<td> <input type='text' id='author' name='author' value='"+author+"' > </td>"
						+ "</tr>"
						
						+ "<tr>"
						+ "<td> <label for='status'>Status </label></td>"
						+ "<td> <input type='hidden' id='status' name='status' value='"+status+"' > <input type='text' id='status' name='status' value='"+status+"' disabled ></td>"
						+ "</tr>"
						
						+ "<tr>"
						+ "<td></td>"
						+ "<td> <button>Update Book</button> </td>"
						+ "</tr>"
						+ "</table>"
						+ "</form>"
						+ "</fieldset>"
						+ "</body>"
						+ "</html>");
				
			}else {
				RequestDispatcher rd=req.getRequestDispatcher("/adminhome");
				req.setAttribute("msg", "No such book id available");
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
