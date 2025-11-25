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

@WebServlet("/deleteconf")
public class DeleteConf extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String id=req.getParameter("id");
		PrintWriter pw=resp.getWriter();
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/school","root","root");
			PreparedStatement ps=c.prepareStatement("Select * from student where stu_id=?");
			ps.setString(1, id);
			ResultSet set=ps.executeQuery();
			if(set.next()) {
				pw.print("<html>"
						+ "<body>"
						+ "<fieldset>"
						+ "<legend>Delete Confrormation</legend>"
						+ "<form action='DeleteStudent' method='post'>"
						+ "<h2>Are you sure to delete</h2>"
						+ "<input type='hidden' id='id' name='id' value='"+id+"'>"
						+ "<button>YES</button>"
						+ "</form>"
						+ "<form action='home' method='post'>"
						+ "<button>NO</button>"
						+ "</form>"
						+ "</fieldset>"
						+ "</body>"
						+ "</html>");
			}else {
				RequestDispatcher rd= req.getRequestDispatcher("deleteStudentById");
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
