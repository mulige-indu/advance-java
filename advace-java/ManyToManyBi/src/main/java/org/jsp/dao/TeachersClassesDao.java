package org.jsp.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import org.jsp.dto.Classes;
import org.jsp.dto.Teachers;

public class TeachersClassesDao {
	EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("manytomany_bi");
	EntityManager entityManager=entityManagerFactory.createEntityManager();
	EntityTransaction entityTransaction=entityManager.getTransaction();
	
	public void saveTeachers(Teachers teachers) {
		entityTransaction.begin();
		entityManager.persist(teachers);
		entityTransaction.commit();
	}
	public void saveClasses(Classes classes) {
		entityTransaction.begin();
		entityManager.persist(classes);
		entityTransaction.commit();
	}
}
