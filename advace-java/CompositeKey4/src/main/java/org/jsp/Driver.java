package org.jsp;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class Driver {
	public static void main(String[] args) {
		EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("compositekey");
		EntityManager entityManager=entityManagerFactory.createEntityManager();
		EntityTransaction entityTransaction=entityManager.getTransaction();
		
		Marks marks=new Marks();
		marks.setId(1);
		
		Exam exam=new Exam();
		exam.setName("mock");
		exam.setMarks(marks);
		
		
		entityTransaction.begin();
		entityManager.persist(exam);
		entityTransaction.commit();
	}
}
