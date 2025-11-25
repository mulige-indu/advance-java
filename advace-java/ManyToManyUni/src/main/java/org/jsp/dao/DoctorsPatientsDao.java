package org.jsp.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import org.jsp.dto.Doctors;

public class DoctorsPatientsDao {
	EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("manytomany_uni");
	EntityManager entityManager=entityManagerFactory.createEntityManager();
	EntityTransaction entityTransaction=entityManager.getTransaction();
	
	public void savevDoctors(Doctors doctors) {
		entityTransaction.begin();
		entityManager.persist(doctors);
		entityTransaction.commit();
		System.out.println("trainer Saved");
	}
	public void updateDoctors(Doctors doctors) {
		entityTransaction.begin();
		entityManager.merge(doctors);
		entityTransaction.commit();
		System.out.println("Doctors");
	}
	public void deleteDoctors(int id) {
		Doctors doctors=entityManager.find(Doctors.class, id);
		if (doctors!=null) {
			entityTransaction.begin();
			entityManager.remove(doctors);
			entityTransaction.commit();
			System.out.println("Doctors Removed");
		} else {
			System.out.println("Doctors Not Found");
		}
	}
	public void fetchDoctors(int id) {
		Doctors doctors=entityManager.find(Doctors.class, id);
		if (doctors!=null) {
			System.out.println(doctors);
		} else {
			System.out.println("Doctors Not Found");
		}
	}
}
