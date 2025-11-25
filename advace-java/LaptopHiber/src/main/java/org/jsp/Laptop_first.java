package org.jsp;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class Laptop_first {
	public static void main(String[] args) {
		Laptop laptop=new Laptop();
		laptop.setLid(1);
		laptop.setLname("Dell");
		laptop.setLprice(83274);
		
		EntityManagerFactory entityManagerFactor=Persistence.createEntityManagerFactory("laptop");
		EntityManager entityManager=entityManagerFactor.createEntityManager();
		EntityTransaction entityTransaction=entityManager.getTransaction();
		
		entityTransaction.begin();
		entityManager.persist(laptop);
		entityTransaction.commit();
	}
}
