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

@WebServlet("/updateStudent")
public class UpdateStudent extends HttpServlet{
	Connection connection;
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String id=req.getParameter("id");
		PrintWriter out=resp.getWriter();
		out.println("<html>");
		out.println("<body>");
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/school","root","root");
			PreparedStatement ps=c.prepareStatement("select * from student where stu_id=?");
			ps.setString(1, id);
			ResultSet set=ps.executeQuery();
			if(set.next()) {
				String name=set.getString(2);
				String email=set.getString(3);
				String address=set.getString(6);
				long contact=set.getLong(5);
				String password=set.getString(4);
				int total_sub=set.getInt(7);
				int std=set.getInt(8);
				

				out.println("<form action='updateSBI' method='get'>");
				out.println("<input type='hidden' name='id' value="+id+"disable><br>");
				out.println("Name<input type='text' name='name' value="+name+"><br>");
				out.println("Email<input type='email' name='email' value="+email+"><br>");
				out.println("Address<input type='text' name='address' value="+address+"><br>");
				out.println("Contact<input type='number' name='contact' value="+contact+"><br>");
				out.println("Password<input type='password' name='password' value="+password+"><br>");
				out.println("total_sub<input type='number' name='total_sub' value="+total_sub+"><br>");
				out.println("std<input type='number' name='std' value="+std+"><br>");
				out.println("<button>Update</button>");
				out.println("</form>");
				out.println("</body>");
				out.println("</html>");
				
			}else {
				RequestDispatcher rd=req.getRequestDispatcher("/home");
				req.setAttribute("msg", "No such Student id available");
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
