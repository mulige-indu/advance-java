package org.jsp.controller;

import java.util.ArrayList;
import java.util.List;

import org.jsp.dao.CustomersProductsDao;
import org.jsp.dto.Customers;
import org.jsp.dto.Products;

public class CustomersProductsController {
	public static void main(String[] args) {
		CustomersProductsDao dao=new CustomersProductsDao();
		
		Products product1=new Products();
		product1.setBname("pen");
		Products product2=new Products();
		product2.setBname("pencil");
		
		List<Products> products=new ArrayList<Products>();
		products.add(product1);
		products.add(product2);
		
		Customers customer1=new Customers();
		customer1.setName("indu");
		Customers customer2=new Customers();
		customer2.setName("sachin");
		
		dao.saveCustomers(customer1);
		dao.saveCustomers(customer2);
	}
}
