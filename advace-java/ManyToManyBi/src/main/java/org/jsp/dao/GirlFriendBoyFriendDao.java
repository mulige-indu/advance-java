package org.jsp.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import org.jsp.dto.Boyfriend;

public class GirlFriendBoyFriendDao {
	EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("manytomany_bi");
	EntityManager entityManager=entityManagerFactory.createEntityManager();
	EntityTransaction entityTransaction=entityManager.getTransaction();
	
	public void saveBoyfriend(Boyfriend boyfriend) {
		entityTransaction.begin();
		entityManager.persist(boyfriend);
		entityTransaction.commit();
	}
}
