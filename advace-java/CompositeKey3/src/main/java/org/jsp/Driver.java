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
		
		Classes classes=new Classes();
		classes.setId(1);
		
		Teachers teachers=new Teachers();
		teachers.setTid(101);
		teachers.setTname("indu");
		teachers.setClasses(classes);
		
		entityTransaction.begin();
		entityManager.persist(teachers);
		entityTransaction.commit();
	}
}
