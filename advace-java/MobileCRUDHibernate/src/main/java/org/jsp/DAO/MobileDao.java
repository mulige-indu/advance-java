package org.jsp.DAO;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import org.jsp.DTO.Mobile;

public class MobileDao {
	EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("mob");
	EntityManager entityManager=entityManagerFactory.createEntityManager();
	EntityTransaction entityTransaction=entityManager.getTransaction();
	public void save(Mobile mobile) {
		entityTransaction.begin();
		entityManager.persist(mobile);
		entityTransaction.commit();
	}
	public void update(Mobile mobile) {
		entityTransaction.begin();
		entityManager.merge(mobile);
		entityTransaction.commit();
	}
	public void delete(int id) {
		Mobile mobile= entityManager.find(Mobile.class, id);
		if (mobile!=null) {
			entityTransaction.begin();
			entityManager.remove(mobile);
			entityTransaction.commit();
			System.out.println("Mobile deleted");
		} else {
			System.out.println("Mobile not found");
		}
	}
	public void fetch(int id) {
		Mobile mobile= entityManager.find(Mobile.class, id);
		System.out.println(mobile);
	}
	public void fetchall() {
		Query query= entityManager.createQuery("SELECT l FROM Mobile l");
		List<Mobile> mobiles=query.getResultList();
		for (Mobile mobile : mobiles) {
			System.out.println(mobile);
		}
		
	}
}
