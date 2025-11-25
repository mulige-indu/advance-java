package org.jsp.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import org.jsp.dto.Building;
import org.jsp.dto.Driver;
import org.jsp.dto.Orderd;

public class BuildingClassesDao {
	private EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("onetomany_uni");
	private EntityManager entityManager=entityManagerFactory.createEntityManager();
	private EntityTransaction entityTransaction=entityManager.getTransaction();
	
	public void saveBuilding(Building building) {
		entityTransaction.begin();
		entityManager.persist(building);
		entityTransaction.commit();
	}
	public void updateBuilding(Building building) {
		entityTransaction.begin();
		entityManager.merge(building);
		entityTransaction.commit();
		System.out.println("Driver Saved");
	}
	public void deleteBuilding(int id) {
		Building building=entityManager.find(Building.class, id);
		if (building!=null) {
			entityTransaction.begin();
			entityManager.remove(building);
			entityTransaction.commit();
			System.out.println("building Removed");
		} else {
			System.out.println("building Not Found");
		}
	}
	public void fetchBuilding(int id) {
		Building building=entityManager.find(Building.class, id);
		if (building!=null) {
			System.out.println(building);
		} else {
			System.out.println("building Not Found");
		}
	}
}
