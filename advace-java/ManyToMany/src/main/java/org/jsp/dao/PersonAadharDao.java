package org.jsp.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import org.jsp.dto.Person;

public class PersonAadharDao {
	EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("onetoone_uni");
	EntityManager entityManager=entityManagerFactory.createEntityManager();
	EntityTransaction entityTransaction=entityManager.getTransaction();
	
	public void savePerson(Person person) {
		entityTransaction.begin();
		entityManager.persist(person);
		entityTransaction.commit();
		System.out.println("Person Saved");
	}
	public void updatePerson(Person person) {
		entityTransaction.begin();
		entityManager.merge(person);
		entityTransaction.commit();
		System.out.println("Person Saved");
	}
	public void deletePerson(int id) {
		Person person=entityManager.find(Person.class, id);
		if (person!=null) {
			entityTransaction.begin();
			entityManager.remove(person);
			entityTransaction.commit();
			System.out.println("Preson Removed");
		} else {
			System.out.println("Person Not Found");
		}
	}
	public void fetchPerson(int id) {
		Person person=entityManager.find(Person.class, id);
		if (person!=null) {
			System.out.println(person);
		} else {
			System.out.println("Person Not Found");
		}
	}
	public void fetchPerson(String email) {
//		Query queue=entityManager.createQuery("Select p from Person p where email =?1");
		Query queue=entityManager.createQuery("Select p from Person p where email= :email");
		queue.setParameter("email", email);
		Person person=(Person) queue.getSingleResult();
		System.out.println(person);
	}
}
