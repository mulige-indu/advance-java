package org.jsp.controller;
import javax.persistence.Cacheable;
// https://shorturl.at/FRNr6
//https://drive.google.com/drive/folders/1czCS4qcR6pvTVTTnrN2DLkEw9DEew75w
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import org.jsp.dto.User;
@Cacheable
public class UserController {
	public static void main(String[] args) {
		EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("cache");
		EntityManager entityManager=entityManagerFactory.createEntityManager();
		EntityTransaction entityTransaction=entityManager.getTransaction();
		
//		User user=new User();
//		user.setName("indu");
//		user.setEmail("indu@gmail.com");
//		user.setPassword("indu123");
//		
//		entityTransaction.begin();
//		entityManager.persist(user);
//		entityTransaction.commit();
		
		User u1=entityManager.find(User.class, 1);
		User u2=entityManager.find(User.class, 1);
		
		System.out.println(u1);
		System.out.println(u2);
		
		EntityManager entityManager2=entityManagerFactory.createEntityManager();
		User u3=entityManager2.find(User.class, 1);
		User u4=entityManager2.find(User.class, 1);
		System.out.println(u3);
		System.out.println(u4);
		
		
	}
}
