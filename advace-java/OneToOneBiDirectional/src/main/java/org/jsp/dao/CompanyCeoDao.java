package org.jsp.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import org.jsp.dto.Ceo;
import org.jsp.dto.Company;

public class CompanyCeoDao {
	EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("onetoone_uni");
	EntityManager entityManager=entityManagerFactory.createEntityManager();
	EntityTransaction entityTransaction=entityManager.getTransaction();
	
	public void saveCompany(Company company) {
		entityTransaction.begin();
		entityManager.persist(company);
		entityTransaction.commit();
		System.out.println("company Saved");
	}
	public void updateCompany(Company company) {
		entityTransaction.begin();
		entityManager.merge(company);
		entityTransaction.commit();
		System.out.println("Person Saved");
	}
	public void deleteCompany(int id) {
		Company company=entityManager.find(Company.class, id);
		if (company!=null) {
			entityTransaction.begin();
			entityManager.remove(company);
			entityTransaction.commit();
			System.out.println("Company Removed");
		} else {
			System.out.println("Company Not Found");
		}
	}
	public void fetchCompany(int id) {
		Company company=entityManager.find(Company.class, id);
		if (company!=null) {
			System.out.println(company);
		} else {
			System.out.println("Company Not Found");
		}
	}
}
