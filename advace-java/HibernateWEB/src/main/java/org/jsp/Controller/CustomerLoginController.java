package org.jsp.Controller;

import java.io.IOException;


import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.jsp.dao.CustomerDao;
import org.jsp.dto.Customer;


@WebServlet("/customerlogin")
public class CustomerLoginController extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String email=req.getParameter("email");
		String password=req.getParameter("password");
		
		CustomerDao dao=CustomerDao.getCustomerDao();
		if (email !=null) {
			if (password !=null) {
				dao.fetchCustomer(email);
				resp.sendRedirect("customerhome.jsp");
			} else {
				System.out.println("No Customer found with email: " + email);
			}
		} else {
			System.out.println("No Customer found with email: " + email);
		}
	}
}
