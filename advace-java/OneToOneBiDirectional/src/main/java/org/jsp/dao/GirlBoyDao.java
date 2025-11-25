package org.jsp.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import org.jsp.dto.AadharCard;
import org.jsp.dto.Girl;
import org.jsp.dto.Person;

public class GirlBoyDao {
	EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("onetoone_bi");
	EntityManager entityManager=entityManagerFactory.createEntityManager();
	EntityTransaction entityTransaction=entityManager.getTransaction();
	
	public void saveGirl(Girl girl) {
		entityTransaction.begin();
		entityManager.persist(girl);
		entityTransaction.commit();
		System.out.println("girl Saved");
	}
	public void updateGirl(Girl girl) {
		entityTransaction.begin();
		entityManager.merge(girl);
		entityTransaction.commit();
		System.out.println("girl Saved");
	}
	public void deleteGirl(int id) {
		Girl girl=entityManager.find(Girl.class, id);
		if (girl!=null) {
			entityTransaction.begin();
			entityManager.remove(girl);
			entityTransaction.commit();
			System.out.println("Girl Removed");
		} else {
			System.out.println("Girl Not Found");
		}
	}
	public void fetchGirl(int id) {
		Girl girl=entityManager.find(Girl.class, id);
		if (girl!=null) {
			System.out.println(girl);
		} else {
			System.out.println("Girl");
		}
	}
}
