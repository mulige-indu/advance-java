package org.jsp.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import org.jsp.dto.Driver;
import org.jsp.dto.Hos;
import org.jsp.dto.Orderd;

public class HosDepDao {
	private EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("onetomany_uni");
	private EntityManager entityManager=entityManagerFactory.createEntityManager();
	private EntityTransaction entityTransaction=entityManager.getTransaction();
	
	public void saveHos(Hos hos) {
		entityTransaction.begin();
		entityManager.persist(hos);
		entityTransaction.commit();
	}
	public void updateHos(Hos hos) {
		entityTransaction.begin();
		entityManager.merge(hos);
		entityTransaction.commit();
		System.out.println("Hos Saved");
	}
	public void deleteHos(int id) {
		Hos hos=entityManager.find(Hos.class, id);
		if (hos!=null) {
			entityTransaction.begin();
			entityManager.remove(hos);
			entityTransaction.commit();
			System.out.println("Hos Removed");
		} else {
			System.out.println("Hos Not Found");
		}
	}
	public void fetchHos(int id) {
		Hos hos=entityManager.find(Hos.class, id);
		if (hos!=null) {
			System.out.println(hos);
		} else {
			System.out.println("Hos Not Found");
		}
	}
}
