package org.jsp;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class Fetch {
	public static void main(String[] args) {
		EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("crud");
		EntityManager entityManager=entityManagerFactory.createEntityManager();
		//1way
//		Query query= entityManager.createQuery("SELECT s FROM Student s WHERE s.semail= :email");
//		query.setParameter("email","indu@gmail.com");
		
		//2way
		Query query= entityManager.createQuery("SELECT s FROM Student s WHERE s.semail= ?1");
		query.setParameter(1,"indu@gmail.com");
		Student student =(Student)query.getSingleResult();
		System.out.println(student);
	}
}
