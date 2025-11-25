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
		
		Patient patient=new Patient();
		patient.setPid(1);
		patient.setPname("indu");
		
		Doctor doctor=new Doctor();
		doctor.setAddress("mlk");
		doctor.setPatient(patient);
		
		entityTransaction.begin();
		entityManager.persist(doctor);
		entityTransaction.commit();
	}
}
