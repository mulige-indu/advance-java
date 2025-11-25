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

@WebServlet("/deletebookbyid")
public class DeleteBookById extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String bid=req.getParameter("bid");
		PrintWriter pw=resp.getWriter();
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/library","root","root");
			PreparedStatement ps=c.prepareStatement("Select * from books where bid=?");
			ps.setString(1, bid);
			ResultSet set=ps.executeQuery();
			if(set.next()) {
				pw.print("<html>"
						+ "<body>"
						+ "<fieldset>"
						+ "<legend>Remove Book Confrormation</legend>"
						+ "<form action='deletebook' method='post'>"
						+ "<h2>Are you sure to delete</h2>"
						+ "<input type='hidden' id='id' name='id' value='"+bid+"'>"
						+ "<button>YES</button>"
						+ "</form>"
						+ "<form action='admin' method='post'>"
						+ "<button>NO</button>"
						+ "</form>"
						+ "</fieldset>"
						+ "</body>"
						+ "</html>");
			}else {
				RequestDispatcher rd= req.getRequestDispatcher("deletebookbyid.html");
				pw.print("<html><body> <h1>No such id found please check</h1></body></html>");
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
