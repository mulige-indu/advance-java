package org.jsp.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import org.jsp.dto.Farmer;
import org.jsp.dto.Orderd;

public class FarmerFieldsDao {
	private EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("onetomany_bi");
	private EntityManager entityManager=entityManagerFactory.createEntityManager();
	private EntityTransaction entityTransaction=entityManager.getTransaction();
	
	public void saveFarmer(Farmer farmer) {
		entityTransaction.begin();
		entityManager.persist(farmer);
		entityTransaction.commit();
	}
	public void updateFarmer(Farmer farmer) {
		entityTransaction.begin();
		entityManager.merge(farmer);
		entityTransaction.commit();
		System.out.println("Farmer Saved");
	}
	public void deleteFarmer(int id) {
		Farmer farmer=entityManager.find(Farmer.class, id);
		if (farmer!=null) {
			entityTransaction.begin();
			entityManager.remove(farmer);
			entityTransaction.commit();
			System.out.println("Farmer Removed");
		} else {
			System.out.println("Farmer Not Found");
		}
	}
	public void fetchFarmer(int id) {
		Farmer farmer=entityManager.find(Farmer.class, id);
		if (farmer!=null) {
			System.out.println(farmer);
		} else {
			System.out.println("Farmer Not Found");
		}
	}
}
