package org.jsp.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import org.jsp.dto.Trainer;

public class TrainerStudentDao {
	EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("manytomany_uni");
	EntityManager entityManager=entityManagerFactory.createEntityManager();
	EntityTransaction entityTransaction=entityManager.getTransaction();
	
	public void savevTrainer(Trainer trainer) {
		entityTransaction.begin();
		entityManager.persist(trainer);
		entityTransaction.commit();
		System.out.println("trainer Saved");
	}
	public void updatevTrainer(Trainer trainer) {
		entityTransaction.begin();
		entityManager.merge(trainer);
		entityTransaction.commit();
		System.out.println("Trainer");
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
	public void fetchTrainer(int id) {
		Trainer trainer=entityManager.find(Trainer.class, id);
		if (trainer!=null) {
			System.out.println(trainer);
		} else {
			System.out.println("Trainer Not Found");
		}
	}
}
