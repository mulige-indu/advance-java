package org.jsp.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import org.jsp.dto.Projects;

public class ProjectsEmployeesDao {
	EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("manytomany_uni");
	EntityManager entityManager=entityManagerFactory.createEntityManager();
	EntityTransaction entityTransaction=entityManager.getTransaction();
	
	public void saveProjects(Projects projects) {
		entityTransaction.begin();
		entityManager.persist(projects);
		entityTransaction.commit();
		System.out.println("Projects Saved");
	}
	public void updateProjects(Projects projects) {
		entityTransaction.begin();
		entityManager.merge(projects);
		entityTransaction.commit();
		System.out.println("Projects");
	}
	public void deleteProjects(int id) {
		Projects projects=entityManager.find(Projects.class, id);
		if (projects!=null) {
			entityTransaction.begin();
			entityManager.remove(projects);
			entityTransaction.commit();
			System.out.println("Projects Removed");
		} else {
			System.out.println("Projects Not Found");
		}
	}
	public void fetchProjects(int id) {
		Projects projects=entityManager.find(Projects.class, id);
		if (projects!=null) {
			System.out.println(projects);
		} else {
			System.out.println("Projects Not Found");
		}
	}
}
