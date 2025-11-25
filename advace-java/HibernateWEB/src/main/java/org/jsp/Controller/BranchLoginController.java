package org.jsp.Controller;

import java.io.IOException;


import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.jsp.dao.BranchDao;
import org.jsp.dto.BranchAdmin;

@WebServlet("/branchlogin")
public class BranchLoginController extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String name=req.getParameter("name");
		String email=req.getParameter("email");
		String password=req.getParameter("password");
		
		BranchDao dao =BranchDao.getBranchDao();
		if (email !=null) {
			dao.fetchBranchAdmin(email);
			resp.sendRedirect("branchhome.jsp");
		} else {
			System.out.println("No BranchAdmin found with email: " + email);
		}
		
	}
}
