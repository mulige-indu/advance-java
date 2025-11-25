package org.jsp.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import org.jsp.dto.Car;
import org.jsp.dto.Engine;


public class CarEngineDao {
	EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("onetoone_uni");
	EntityManager entityManager=entityManagerFactory.createEntityManager();
	EntityTransaction entityTransaction=entityManager.getTransaction();
	
	public void saveCar(Car car) {
		entityTransaction.begin();
		entityManager.persist(car);
		entityTransaction.commit();
		System.out.println("car details Saved");
	}
	public void updateCar(Car car) {
		entityTransaction.begin();
		entityManager.merge(car);
		entityTransaction.commit();
		System.out.println("Car details updated");
	}
	public void deleteCar(int carnum) {
		Car car=entityManager.find(Car.class, carnum);
		if (car!=null) {
			entityTransaction.begin();
			entityManager.remove(car);
			entityTransaction.commit();
			System.out.println("car details Removed");
		} else {
			System.out.println("car details Not Found");
		}
	}
	public void fetchCar(int carnum) {
		Car car=entityManager.find(Car.class, carnum);
		if (car!=null) {
			System.out.println(car);
		} else {
			System.out.println("Car details Not Found");
		}
	}
	public void saveEngine(Engine engine) {
		entityTransaction.begin();
		entityManager.persist(engine);
		entityTransaction.commit();
		System.out.println("engine details Saved");
	}
	public void updateEngine(Engine engine) {
		entityTransaction.begin();
		entityManager.merge(engine);
		entityTransaction.commit();
		System.out.println("Car details updated");
	}
	public void deleteEngine(int Enum) {
		Engine engine=entityManager.find(Engine.class, Enum);
		if (engine!=null) {
			entityTransaction.begin();
			entityManager.remove(engine);
			entityTransaction.commit();
			System.out.println("car details Removed");
		} else {
			System.out.println("car details Not Found");
		}
	}
	public void fetchEngine(int Enum) {
		Engine engine=entityManager.find(Engine.class, Enum);
		if (engine!=null) {
			System.out.println(engine);
		} else {
			System.out.println("Car details Not Found");
		}
	}
}
