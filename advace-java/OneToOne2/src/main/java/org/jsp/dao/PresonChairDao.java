package org.jsp.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;


import org.jsp.dto.Person;


public class PresonChairDao {
	EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("onetoone_uni");
	EntityManager entityManager=entityManagerFactory.createEntityManager();
	EntityTransaction entityTransaction=entityManager.getTransaction();
	
	public void savePerson(Person person) {
		entityTransaction.begin();
		entityManager.persist(person);
		entityTransaction.commit();
		System.out.println("person Saved");
	}
	public void updatePerson(Person person) {
		entityTransaction.begin();
		entityManager.merge(person);
		entityTransaction.commit();
		System.out.println("Person Saved");
	}
	public void deleteperson(int id) {
		Person person=entityManager.find(Person.class, id);
		if (person!=null) {
			entityTransaction.begin();
			entityManager.remove(person);
			entityTransaction.commit();
			System.out.println("Person Removed");
		} else {
			System.out.println("Person Not Found");
		}
	}
	public void fetchperson(int id) {
		Person person=entityManager.find(Person.class, id);
		if (person!=null) {
			System.out.println(person);
		} else {
			System.out.println("Person Not Found");
		}
	}
}
