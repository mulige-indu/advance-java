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

@WebServlet("/displaybook")
public class DisplayBook extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String bid=req.getParameter("bid");
		PrintWriter pw=resp.getWriter();
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/library","root","root");
			PreparedStatement ps=c.prepareStatement("Select * from books where id=?");
			ps.setString(1, bid);
			ResultSet set=ps.executeQuery();
			if(set.next()) {
				String name=set.getString(2);
				String author=set.getString(3);
				String status=set.getString(4);
				

				pw.print("<html>"
						+ "<body>"
						+ "<fieldset>"
						+ "<legend>Display Book Form</legend>"
						+ "<form action='adminhome' method='post'>"
						+ "<table>"
						
						+ "<tr>"
						+ "<td> <label for='id'>Book ID </label></td>"
						+ "<td> <input type='text'  name='id' value='"+bid+"' disabled ></td>"
						+ "</tr>"
						
						+ "<tr>"
						+ "<td> <label for='id'>Book Name </label></td>"
						+ "<td> <input type='text'  name='id' value='"+name+"' disabled ></td>"
						+ "</tr>"
						
						+ "<tr>"
						+ "<td> <label for='id'>Book Author </label></td>"
						+ "<td> <input type='text'  name='id' value='"+author+"' disabled ></td>"
						+ "</tr>"
						
						+ "<tr>"
						+ "<td> <label for='id'>Book Status </label></td>"
						+ "<td> <input type='text'  name='id' value='"+status+"' disabled ></td>"
						+ "</tr>"
						
						+ "<tr>"
						+ "<td></td>"
						+ "<td> <button>Go to Home</button> </td>"
						+ "</tr>"
						+ "</table>"
						+ "</form>"
						+ "</fieldset>"
						+ "</body>"
						+ "</html>");
				
			}else {
				RequestDispatcher rd=req.getRequestDispatcher("/adminhome");
				req.setAttribute("msg", "No such Book id available");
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
