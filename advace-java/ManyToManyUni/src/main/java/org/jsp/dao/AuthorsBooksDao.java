package org.jsp.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import org.jsp.dto.Authors;

public class AuthorsBooksDao {
	EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("manytomany_uni");
	EntityManager entityManager=entityManagerFactory.createEntityManager();
	EntityTransaction entityTransaction=entityManager.getTransaction();
	
	public void savevAuthors(Authors authors) {
		entityTransaction.begin();
		entityManager.persist(authors);
		entityTransaction.commit();
		System.out.println("trainer Saved");
	}
	public void updatevAuthors(Authors authors) {
		entityTransaction.begin();
		entityManager.merge(authors);
		entityTransaction.commit();
		System.out.println("Authors");
	}
	public void deleteAuthors(int id) {
		Authors authors=entityManager.find(Authors.class, id);
		if (authors!=null) {
			entityTransaction.begin();
			entityManager.remove(authors);
			entityTransaction.commit();
			System.out.println("Authors Removed");
		} else {
			System.out.println("Authors Not Found");
		}
	}
	public void fetchTrainer(int id) {
		Authors authors=entityManager.find(Authors.class, id);
		if (authors!=null) {
			System.out.println(authors);
		} else {
			System.out.println("Trainer Not Found");
		}
	}
}
