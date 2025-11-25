package org.jsp.DAO;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import org.jsp.DTO.Libaray;

public class LibraryDao {
	EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("lib");
	EntityManager entityManager=entityManagerFactory.createEntityManager();
	EntityTransaction entityTransaction=entityManager.getTransaction();
	public void save(Libaray libaray) {
		entityTransaction.begin();
		entityManager.persist(libaray);
		entityTransaction.commit();
	}
	public void update(Libaray libaray) {
		entityTransaction.begin();
		entityManager.merge(libaray);
		entityTransaction.commit();
	}
	public void delete(int id) {
		Libaray libaray= entityManager.find(Libaray.class, id);
		if (libaray!=null) {
			entityTransaction.begin();
			entityManager.remove(libaray);
			entityTransaction.commit();
			System.out.println("Libaray deleted");
		} else {
			System.out.println("Libaray not found");
		}
	}
	public void fetch(int id) {
		Libaray libaray= entityManager.find(Libaray.class, id);
		System.out.println(libaray);
	}
	public void fetchall() {
		Query query= entityManager.createQuery("SELECT l FROM Libaray l");
		List<Libaray> libarays=query.getResultList();
		for (Libaray libaray : libarays) {
			System.out.println(libaray);
		}
		
	}
}
