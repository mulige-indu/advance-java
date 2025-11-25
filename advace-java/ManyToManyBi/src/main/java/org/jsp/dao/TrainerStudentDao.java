package org.jsp.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import org.jsp.dto.Trainer;

public class TrainerStudentDao {
	EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("manytomany_bi");
	EntityManager entityManager=entityManagerFactory.createEntityManager();
	EntityTransaction entityTransaction=entityManager.getTransaction();
	
	public void saveTrainer(Trainer trainer) {
		entityTransaction.begin();
		entityManager.persist(trainer);
		entityTransaction.commit();
	}
}
