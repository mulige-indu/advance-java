package org.jsp.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import org.jsp.dto.Board;
import org.jsp.dto.Company;
import org.jsp.dto.Student;

public class BoardClassDao {
	EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("onetoone_uni");
	EntityManager entityManager=entityManagerFactory.createEntityManager();
	EntityTransaction entityTransaction=entityManager.getTransaction();
	
	public void saveBoard(Board board) {
		entityTransaction.begin();
		entityManager.persist(board);
		entityTransaction.commit();
		System.out.println("board Saved");
	}
	public void updateBoard(Board company) {
		entityTransaction.begin();
		entityManager.merge(company);
		entityTransaction.commit();
		System.out.println("Board Saved");
	}
	public void deleteBoard(int id) {
		Board company=entityManager.find(Board.class, id);
		if (company!=null) {
			entityTransaction.begin();
			entityManager.remove(company);
			entityTransaction.commit();
			System.out.println("Board Removed");
		} else {
			System.out.println("Board Not Found");
		}
	}
	public void fetchBoard(int id) {
		Board company=entityManager.find(Board.class, id);
		if (company!=null) {
			System.out.println(company);
		} else {
			System.out.println("Board Not Found");
		}
	}
}
