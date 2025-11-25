//package org.jsp.dao;
//
//import javax.persistence.EntityManager;
//import javax.persistence.EntityManagerFactory;
//import javax.persistence.EntityTransaction;
//import javax.persistence.Persistence;
//
//import org.jsp.dto.Garden;
//
//public class GardenFlowersDao {
//	private EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("onetomany_uni");
//	private EntityManager entityManager=entityManagerFactory.createEntityManager();
//	private EntityTransaction entityTransaction=entityManager.getTransaction();
//	
//	public void saveDriver(Garden garden) {
//		entityTransaction.begin();
//		entityManager.persist(garden);
//		entityTransaction.commit();
//	}
//	public void updateDriver(Garden garden) {
//		entityTransaction.begin();
//		entityManager.merge(garden);
//		entityTransaction.commit();
//		System.out.println("Garden ");
//	}
//	public void deleteDriver(int id) {
//		Garden garden=entityManager.find(Garden.class, id);
//		if (garden!=null) {
//			entityTransaction.begin();
//			entityManager.remove(garden);
//			entityTransaction.commit();
//			System.out.println("Garden Removed");
//		} else {
//			System.out.println("Garden Not Found");
//		}
//	}
//	public void fetchDriver(int id) {
//		Garden garden=entityManager.find(Garden.class, id);
//		if (garden!=null) {
//			System.out.println(garden);
//		} else {
//			System.out.println("Garden Not Found");
//		}
//	}
//}
