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
		
		Buliding buliding=new Buliding();
		buliding.setBid(1);
		buliding.setBname("indu");
		
		Rooms rooms=new Rooms();
		rooms.setName("goa");
		rooms.setBuliding(buliding);
		
		entityTransaction.begin();
		entityManager.persist(rooms);
		entityTransaction.commit();
	}
}
