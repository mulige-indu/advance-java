package org.jsp;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class SaveStudent {
	public static void main(String[] args) {
		Student student=new Student();
		student.setSid(2);
		student.setSname("sachin");
		student.setSemail("sachin@gmail.com");
		student.setSpassword("sachin123");
		student.setSaddress("nkd");
		EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("crud");
		EntityManager entityManager=entityManagerFactory.createEntityManager();
		EntityTransaction entityTransaction=entityManager.getTransaction();
		entityTransaction.begin();
		entityManager.persist(student);
		entityTransaction.commit();
	}
}
