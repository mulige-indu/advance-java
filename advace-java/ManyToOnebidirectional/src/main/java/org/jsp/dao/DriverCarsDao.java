package org.jsp.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import org.jsp.dto.Cars;
import org.jsp.dto.Driver;
import org.jsp.dto.Orderd;

public class DriverCarsDao {
	private EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("onetomany_bi");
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
	public void saveCars(Cars cars) {
		entityTransaction.begin();
		entityManager.persist(cars);
		entityTransaction.commit();
	}
	public void updatevCars(Cars cars) {
		entityTransaction.begin();
		entityManager.merge(cars);
		entityTransaction.commit();
		System.out.println("Cars ");
	}
	public void deleteCars(int id) {
		Cars cars=entityManager.find(Cars.class, id);
		if (cars!=null) {
			entityTransaction.begin();
			entityManager.remove(cars);
			entityTransaction.commit();
			System.out.println("Cars Removed");
		} else {
			System.out.println("Cars Not Found");
		}
	}
	public void fetchCars(int id) {
		Cars cars=entityManager.find(Cars.class, id);
		if (cars!=null) {
			System.out.println(cars);
		} else {
			System.out.println("Cars Not Found");
		}
	}
}
