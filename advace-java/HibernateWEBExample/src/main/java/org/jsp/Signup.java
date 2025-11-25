package org.jsp;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.jsp.dao.UserDao;
import org.jsp.dto.User;

@WebServlet("/signup")
public class Signup extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String name=req.getParameter("name");
		String email=req.getParameter("email");
		String password=req.getParameter("password");
		
		if(req.getMethod().equals("POST")) {
			try {
				User user=new User();
				user.setName(name);
				user.setEmail(email);
				user.setPassword(password);
				UserDao dao = UserDao.getUserDao();
				dao.SaveUser(user);
			} catch (Exception e) {
				
			}
		}
	}
}
