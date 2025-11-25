package org.jsp.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import org.jsp.dto.Trainer;

public class StudentsTrainerDao {
	private EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("onetomany_uni");
	private EntityManager entityManager=entityManagerFactory.createEntityManager();
	private EntityTransaction entityTransaction=entityManager.getTransaction();
	
	public void saveTrainer(Trainer trainer) {
		entityTransaction.begin();
		entityManager.persist(trainer);
		entityTransaction.commit();
	}
	public void updateTrainer(Trainer trainer) {
		entityTransaction.begin();
		entityManager.merge(trainer);
		entityTransaction.commit();
		System.out.println("Person Saved");
	}
	public void deleteTrainer(int id) {
		Trainer trainer=entityManager.find(Trainer.class, id);
		if (trainer!=null) {
			entityTransaction.begin();
			entityManager.remove(trainer);
			entityTransaction.commit();
			System.out.println("Trainer Removed");
		} else {
			System.out.println("Trainer Not Found");
		}
	}
	public void fetch(int id) {
		Trainer trainer=entityManager.find(Trainer.class, id);
		if (trainer!=null) {
			System.out.println(trainer);
		} else {
			System.out.println("Trainer Not Found");
		}
	}
}
