package org.jsp.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import org.jsp.dto.Driver;
import org.jsp.dto.Orderd;

public class DriverCarsDao {
	private EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("onetomany_uni");
	private EntityManager entityManager=entityManagerFactory.createEntityManager();
	private EntityTransaction entityTransaction=entityManager.getTransaction();
	
	public void saveDriver(Driver driver) {
		entityTransaction.begin();
		entityManager.persist(driver);
		entityTransaction.commit();
	}
	public void updateDriver(Driver driver) {
		entityTransaction.begin();
		entityManager.merge(driver);
		entityTransaction.commit();
		System.out.println("Driver Saved");
	}
	public void deleteDriver(int id) {
		Driver driver=entityManager.find(Driver.class, id);
		if (driver!=null) {
			entityTransaction.begin();
			entityManager.remove(driver);
			entityTransaction.commit();
			System.out.println("Driver Removed");
		} else {
			System.out.println("Driver Not Found");
		}
	}
	public void fetchDriver(int id) {
		Driver driver=entityManager.find(Driver.class, id);
		if (driver!=null) {
			System.out.println(driver);
		} else {
			System.out.println("Driver Not Found");
		}
	}
}
