package org.jsp.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import org.jsp.dto.Restaurants;

public class RestaurantsDishesDao {
	EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("manytomany_uni");
	EntityManager entityManager=entityManagerFactory.createEntityManager();
	EntityTransaction entityTransaction=entityManager.getTransaction();
	
	public void saveRestaurants(Restaurants restaurants) {
		entityTransaction.begin();
		entityManager.persist(restaurants);
		entityTransaction.commit();
		System.out.println("Restaurants Saved");
	}
	public void updateRestaurants(Restaurants restaurants) {
		entityTransaction.begin();
		entityManager.merge(restaurants);
		entityTransaction.commit();
		System.out.println("Restaurants");
	}
	public void deleteRestaurants(int id) {
		Restaurants restaurants=entityManager.find(Restaurants.class, id);
		if (restaurants!=null) {
			entityTransaction.begin();
			entityManager.remove(restaurants);
			entityTransaction.commit();
			System.out.println("Restaurants Removed");
		} else {
			System.out.println("Restaurants Not Found");
		}
	}
	public void fetchRestaurants(int id) {
		Restaurants restaurants=entityManager.find(Restaurants.class, id);
		if (restaurants!=null) {
			System.out.println(restaurants);
		} else {
			System.out.println("Restaurants Not Found");
		}
	}
}
