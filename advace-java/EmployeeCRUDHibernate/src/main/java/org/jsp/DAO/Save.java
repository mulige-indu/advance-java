package org.jsp.DAO;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import org.jsp.DTO.Employee;

public class Save {
	public static void main(String[] args) {
		Employee employee=new Employee();
		employee.setEid(2);
		employee.setEname("sachin");
		employee.setEemail("sachin@gmail.com");
		employee.setEpassword("indu123");
		EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("emp");
		EntityManager entityManager=entityManagerFactory.createEntityManager();
		EntityTransaction entityTransaction=entityManager.getTransaction();
		
		entityTransaction.begin();
		entityManager.persist(employee);
		entityTransaction.commit();
	}
}
