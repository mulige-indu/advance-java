package org.jsp.Controller;

import java.io.IOException;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.jsp.dao.CustomerDao;
import org.jsp.dto.Customer;


@WebServlet("/customersignup")
public class CustomerController extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String name=req.getParameter("name");
		String email=req.getParameter("email");
		String password=req.getParameter("password");
		
		Customer customer=new Customer();
		customer.setName(name);
		customer.setEmail(email);
		customer.setPassword(password);
		
//		CustomerDao dao=new CustomerDao();
//		dao.SaveCustomer(customer);
		
		resp.sendRedirect("customerlogin.jsp");
	}
}
