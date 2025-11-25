package org.jsp.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import org.jsp.dto.User;

public class BuyerDao {
	EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("hibernatewebexample");
	EntityManager entityManager=entityManagerFactory.createEntityManager();
	EntityTransaction entityTransaction=entityManager.getTransaction();
	
	private UserDao() {
		
	}
	
	public void SaveUser(User user) {
		entityTransaction.begin();
		entityManager.persist(user);
		entityTransaction.commit();
	}
	private static UserDao dao;
	
	public static UserDao getUserDao() {
		if(dao ==null) {
			dao =new UserDao();
		}
		return dao;
	}
}
