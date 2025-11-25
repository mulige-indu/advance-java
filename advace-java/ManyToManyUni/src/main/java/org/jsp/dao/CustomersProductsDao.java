package org.jsp.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import org.jsp.dto.Customers;

public class CustomersProductsDao {
	EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("manytomany_uni");
	EntityManager entityManager=entityManagerFactory.createEntityManager();
	EntityTransaction entityTransaction=entityManager.getTransaction();
	
	public void saveCustomers(Customers customers) {
		entityTransaction.begin();
		entityManager.persist(customers);
		entityTransaction.commit();
		System.out.println("customers Saved");
	}
	public void updateCustomers(Customers customers) {
		entityTransaction.begin();
		entityManager.merge(customers);
		entityTransaction.commit();
		System.out.println("customers");
	}
	public void deleteCustomers(int id) {
		Customers customers=entityManager.find(Customers.class, id);
		if (customers!=null) {
			entityTransaction.begin();
			entityManager.remove(customers);
			entityTransaction.commit();
			System.out.println("customers Removed");
		} else {
			System.out.println("customers Not Found");
		}
	}
	public void fetchCustomers(int id) {
		Customers customers=entityManager.find(Customers.class, id);
		if (customers!=null) {
			System.out.println(customers);
		} else {
			System.out.println("customers Not Found");
		}
	}
}
