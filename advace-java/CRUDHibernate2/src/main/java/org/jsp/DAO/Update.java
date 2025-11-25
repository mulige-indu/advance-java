package org.jsp.DAO;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import org.jsp.DTO.Employee;

public class Update {
	public static void main(String[] args) {
		Employee employee=new Employee();
		employee.setEid(2);
		employee.setEname("sachin");
		employee.setEemail("sachin@gmail.com");
		employee.setEpassword("sachin123");
		EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("emp");
		EntityManager entityManager=entityManagerFactory.createEntityManager();
		EntityTransaction entityTransaction=entityManager.getTransaction();
		
		entityTransaction.begin();
		entityManager.merge(employee);
		entityTransaction.commit();
	}
}
