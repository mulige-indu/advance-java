package org.jsp.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import org.jsp.dto.Orderd;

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
}
