package org.jsp;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class Driver {
	public static void main(String[] args) {
		EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("compositekey");
		EntityManager entityManager=entityManagerFactory.createEntityManager();
		EntityTransaction entityTransaction=entityManager.getTransaction();
		
		Order order=new Order();
		order.setEmail("indu@gamil.com");
		order.setId(1);
		
		Product product=new Product();
		product.setAddress("mlk");
		product.setOrder(order);
		
		entityTransaction.begin();
		entityManager.persist(product);
		entityTransaction.commit();
	}
}
