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

@WebServlet("/displayAll")
public class DisplayAll extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/school","root","root");
			PrintWriter pw=resp.getWriter();
			pw.print("<html> <head><style>table, th, td { text-align: center; }</style></head><body>");
			for (int i = 1; i <=10; i++) {	
				PreparedStatement ps=c.prepareStatement("select * from student where std=? ");
				ps.setInt(1, i);
				ResultSet set = ps.executeQuery();
				pw.print("<h1>Class "+i+" students details</h1>");
				pw.print("<table border='2px solid' width='1200px'>"
						+ "<thead> <tr> <th>ID</th> <th>Name</th> <th>E-mail</th> <th>Password</th> <th>Contact</th> <th>Address</th> <th>Total Number of subjects</th> <th>Class</th> <th>Edit</th> <th>Delete</th> </tr> </thead>");
				while(set.next()) {
					String id=set.getString(1);
					String name=set.getString(2);
					String email=set.getString(3);
					String address=set.getString(6);
					String contact=set.getString(5);
					String password=set.getString(4);
					int total_sub=set.getInt(7);
					int std=set.getInt(8);
					pw.print("<tr>"
							+ "<td>"+id+"</td>"
							+ "<td>"+name+"</td>"
							+ "<td>"+email+"</td>"
							+ "<td>"+address+"</td>"
							+ "<td>"+contact+"</td>"
							+ "<td>"+password+"</td>"
							+ "<td>"+total_sub+"</td>"
							+ "<td>"+std+"</td>"
							+ "<td>"
							+ "<form action='updateStudent' method='get'>"
							+ "<input type='hidden' name='id' value='"+id+"' >"
							+ "<button>Update</button>"
							+ "</form>"
							+ "</td>"
							+ "<td>"
							+ "<form action='deleteconf' method='post'>"
							+ "<input type='hidden' name='id' value='"+id+"' >"
							+ "<button>Delete</button>"
							+ "</form>"
							+ "</td>"
							+ "</tr>");
					
				}
				pw.print("</table>");
			}
			pw.print("</body></html>");
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
