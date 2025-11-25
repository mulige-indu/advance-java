package org.jsp.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import org.jsp.dto.Company;
import org.jsp.dto.Pen;
import org.jsp.dto.Student;

public class PenRefileDao {
	EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("onetoone_uni");
	EntityManager entityManager=entityManagerFactory.createEntityManager();
	EntityTransaction entityTransaction=entityManager.getTransaction();
	
	public void savePen(Pen pen) {
		entityTransaction.begin();
		entityManager.persist(pen);
		entityTransaction.commit();
		System.out.println("pen Saved");
	}
	public void updatePen(Pen pen) {
		entityTransaction.begin();
		entityManager.merge(pen);
		entityTransaction.commit();
		System.out.println("pen Saved");
	}
	public void deletePen(int id) {
		Pen pen=entityManager.find(Pen.class, id);
		if (pen!=null) {
			entityTransaction.begin();
			entityManager.remove(pen);
			entityTransaction.commit();
			System.out.println("Pen Removed");
		} else {
			System.out.println("Pen Not Found");
		}
	}
	public void fetctpen(int id) {
		Pen pen=entityManager.find(Pen.class, id);
		if (pen!=null) {
			System.out.println(pen);
		} else {
			System.out.println("Pen Not Found");
		}
	}
}
