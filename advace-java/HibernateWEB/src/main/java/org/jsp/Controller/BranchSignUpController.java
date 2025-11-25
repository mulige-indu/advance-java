package org.jsp.Controller;

import java.io.IOException;


import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.jsp.dao.BranchDao;
import org.jsp.dto.BranchAdmin;

@WebServlet("/branchsignup")
public class BranchSignUpController extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String name=req.getParameter("name");
		String email=req.getParameter("email");
		String password=req.getParameter("password");
		
		if(req.getMethod().equals("POST")) {
			try {
				BranchAdmin branchAdmin=new BranchAdmin();
				branchAdmin.setName(name);
				branchAdmin.setEmail(email);
				branchAdmin.setPassword(password);
				BranchDao dao = BranchDao.getBranchDao();
				dao.SaveBrachAdmin(branchAdmin);
				resp.sendRedirect("branchlogin.jsp");
			} catch (Exception e) {
				
			}
		}
	}
}
