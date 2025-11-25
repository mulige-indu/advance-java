package org.jsp;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class UpdateStudent {
	public static void main(String[] args) {
		Student student=new Student();
		student.setSid(1);
		student.setSname("indu");
		student.setSemail("indu@gmail.com");
		student.setSpassword("indu123");
		student.setSaddress("nkd");
		EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("crud");
		EntityManager entityManager=entityManagerFactory.createEntityManager();
		EntityTransaction entityTransaction=entityManager.getTransaction();
		entityTransaction.begin();
		entityManager.merge(student);
		entityTransaction.commit();
	}
}
