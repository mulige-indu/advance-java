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
@WebServlet("/barrowerdetails")
public class BarrowerDetails extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String cus_id=req.getParameter("cus_id");
		PrintWriter pw= resp.getWriter();
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection c= DriverManager.getConnection("jdbc:mysql://localhost:3306/library","root","root");
			PreparedStatement ps=c.prepareStatement("select * from user where id=?");
			ps.setString(1, cus_id);
			ResultSet set=ps.executeQuery();
			
			if(set.next()) {
				String name=set.getString(2);
				String email=set.getString(3);
				String address=set.getString(4);
				long contact=set.getLong(5);
				pw.print( "<html>"
						+ "<body>"
						+ "<fieldset>"
						+ "<legend>Details of "+name+"</legend>"
						+ "<form action='' method='post'>"
						+ "<table>"
						+ "<tr>"
						+ "<td> <label for='id'> ID </label></td>"
						+ "<td> <input type='text' name='id' value='"+cus_id+"' disabled> </td>"
						+ "</tr>"
						
						+ "<tr>"
						+ "<td> <label for='name'>Name </label></td>"
						+ "<td> <input type='text' id='name' name='name' value='"+name+"'disabled > </td>"
						+ "</tr>"
						+ "<tr>"
						+ "<td> <label for='mail'>E-mail </label></td>"
						+ "<td> <input type='email' id='mail' name='mail' value='"+email+"' disabled> </td>"
						+ "</tr>"
						+ "<tr>"
						+ "<td> <label for='address'>Address </label></td>"
						+ "<td> <input type='text' id='address' name='address' value='"+address+"' disabled > </td>"
						+ "</tr>"
						+ "<tr>"
						+ "<td> <label for='contact'>Contact </label></td>"
						+ "<td> <input type='number' id='contact' name='contact' value='"+contact+"'disabled > </td>"
						+ "</tr>"
						+ "</table>"
						+ "</form>"
						+ "</fieldset>");
				
					ps=c.prepareStatement("SELECT * FROM books WHERE status = ?");
					ps.setString(1, cus_id);
					set=ps.executeQuery();
					

					pw.print("<html><body><caption>Barrowed Books</caption>"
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
								+ "<button>"+status+"</button>"
								+ "</td>"
								+ "</tr>");
						
					}
					pw.print("</table>");
					
					pw.println( "</body>"
						+ "</html>");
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

