package org.jsp.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import org.jsp.dto.Orderd;
import org.jsp.dto.Product;

public class ProductOrderDao {
	private EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("onetomany_uni");
	private EntityManager entityManager=entityManagerFactory.createEntityManager();
	private EntityTransaction entityTransaction=entityManager.getTransaction();
	
	public void saveOrder(Orderd order) {
		entityTransaction.begin();
		entityManager.persist(order);
		entityTransaction.commit();
	}
	public void updateOrder(Orderd order) {
		entityTransaction.begin();
		entityManager.merge(order);
		entityTransaction.commit();
		System.out.println("Person Saved");
	}
	public void deleteOrder(int id) {
		Orderd order=entityManager.find(Orderd.class, id);
		if (order!=null) {
			entityTransaction.begin();
			entityManager.remove(order);
			entityTransaction.commit();
			System.out.println("Orderd Removed");
		} else {
			System.out.println("Orderd Not Found");
		}
	}
	public void fetchOrder(int id) {
		Orderd order=entityManager.find(Orderd.class, id);
		if (order!=null) {
			System.out.println(order);
		} else {
			System.out.println("Orderd Not Found");
		}
	}
	public void saveProduct(Product product) {
		entityTransaction.begin();
		entityManager.persist(product);
		entityTransaction.commit();
	}
	public void updateProduct(Product product) {
		entityTransaction.begin();
		entityManager.merge(product);
		entityTransaction.commit();
		System.out.println("Product");
	}
	public void deletevProduct(int id) {
		Product product=entityManager.find(Product.class, id);
		if (product!=null) {
			entityTransaction.begin();
			entityManager.remove(product);
			entityTransaction.commit();
			System.out.println("Product Removed");
		} else {
			System.out.println("Product Not Found");
		}
	}
	public void fetchProduct(int id) {
		Product product=entityManager.find(Product.class, id);
		if (product!=null) {
			System.out.println(product);
		} else {
			System.out.println("Product Not Found");
		}
	}
}
