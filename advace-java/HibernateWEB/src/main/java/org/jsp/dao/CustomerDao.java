package org.jsp.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import org.jsp.dto.Customer;

public class CustomerDao {
	EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("inventory");
	EntityManager entityManager=entityManagerFactory.createEntityManager();
	EntityTransaction entityTransaction=entityManager.getTransaction();
	
	 private CustomerDao() {
	    	
		}
	 public void SaveCustomer(Customer customer) {
			entityTransaction.begin();
			entityManager.persist(customer);
			entityTransaction.commit();
		}
	 public Customer fetchCustomer(String email) {
	        try {
	        	 Query queue=entityManager.createQuery("Select p from Customer p where email= :email");
				 queue.setParameter("email", email);
	            return (Customer) queue.getSingleResult(); 
	        } catch (Exception e) {
	            System.out.println("No Customer found with email: " + email);
	            return null;
	        }
	    }
	
		private static CustomerDao dao;
		
		public static CustomerDao getCustomerDao() {
			if(dao ==null) {
				dao =new CustomerDao();
			}
			return dao;
		}
		
}
