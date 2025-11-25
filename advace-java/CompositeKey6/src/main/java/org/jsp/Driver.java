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
		
		Book book=new Book();
		book.setId(1);
		book.setName("geetha");
		
		Author author=new Author();
		author.setAname("indu");
		author.setBook(book);
		
		entityTransaction.begin();
		entityManager.persist(author);
		entityTransaction.commit();
	}
}
