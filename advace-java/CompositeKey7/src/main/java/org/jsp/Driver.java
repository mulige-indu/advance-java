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
		
		Account account=new Account();
		account.setId(1);
		
		Bank bank=new Bank();
		bank.setAname("UCO");
		bank.setAccount(account);
		
		entityTransaction.begin();
		entityManager.persist(bank);
		entityTransaction.commit();
	}
}
