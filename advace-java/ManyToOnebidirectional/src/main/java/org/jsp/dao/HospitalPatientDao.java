package org.jsp.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import org.jsp.dto.Hospital;
import org.jsp.dto.Orderd;

public class HospitalPatientDao {
	private EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("onetomany_bi");
	private EntityManager entityManager=entityManagerFactory.createEntityManager();
	private EntityTransaction entityTransaction=entityManager.getTransaction();
	
	public void saveHospital(Hospital hospital) {
		entityTransaction.begin();
		entityManager.persist(hospital);
		entityTransaction.commit();
	}
	public void updateHospital(Hospital hospital) {
		entityTransaction.begin();
		entityManager.merge(hospital);
		entityTransaction.commit();
		System.out.println("Hospital Saved");
	}
	public void deleteHospital(int id) {
		Hospital hospital=entityManager.find(Hospital.class, id);
		if (hospital!=null) {
			entityTransaction.begin();
			entityManager.remove(hospital);
			entityTransaction.commit();
			System.out.println("Hospital Removed");
		} else {
			System.out.println("Hospital Not Found");
		}
	}
	public void fetchHospital(int id) {
		Hospital hospital=entityManager.find(Hospital.class, id);
		if (hospital!=null) {
			System.out.println(hospital);
		} else {
			System.out.println("Hospital Not Found");
		}
	}
}
