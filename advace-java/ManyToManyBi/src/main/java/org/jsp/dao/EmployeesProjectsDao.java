package org.jsp.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import org.jsp.dto.Employees;

public class EmployeesProjectsDao {
	EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("manytomany_bi");
	EntityManager entityManager=entityManagerFactory.createEntityManager();
	EntityTransaction entityTransaction=entityManager.getTransaction();
	
	public void saveEmployees(Employees employees) {
		entityTransaction.begin();
		entityManager.persist(employees);
		entityTransaction.commit();
	}
}
