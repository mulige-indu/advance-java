package org.jsp.controller;

import java.util.ArrayList;
import java.util.List;

import org.jsp.dao.ProductOrderDao;
import org.jsp.dto.Orderd;
import org.jsp.dto.Product;

public class OrderProductController {
	public static void main(String[] args) {
		ProductOrderDao dao=new ProductOrderDao();
		
		Product product1=new Product();
		product1.setId(1);
		product1.setProductName("Apple 16e");
		product1.setCost(1999990);
		
		Product product2=new Product();
		product2.setId(2);
		product2.setProductName("Apple 16");
		product2.setCost(1999990);
		
		Product product3=new Product();
		product3.setId(3);
		product3.setProductName("Apple 16e 20w Charger");
		product3.setCost(1999990);
		
		List<Product> products=new ArrayList<Product>();
		products.add(product1);
		products.add(product2);
		products.add(product3);
		
		Orderd order=new Orderd();
		order.setId(101);
		order.setPaymentMode("Axis Bank Filpkart master Card");
		order.setProducts(products);
		
//		dao.saveOrder(order);
//		dao.updateOrder(order);
//		dao.deleteOrder(1);
//		dao.fetchOrder(1);
		
		dao.saveProduct(product1);
		dao.saveProduct(product2);
		dao.saveProduct(product3);
		
		dao.saveOrder(order);
//		dao.saveProduct(product1);
	}
}
