package org.jsp.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import org.jsp.dto.BranchAdmin;

public class BranchDao {
	EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("inventory");
	EntityManager entityManager=entityManagerFactory.createEntityManager();
	EntityTransaction entityTransaction=entityManager.getTransaction();
	
    private BranchDao() {
    	
	}
	
    public void SaveBrachAdmin(BranchAdmin branchAdmin) {
		entityTransaction.begin();
		entityManager.persist(branchAdmin);
		entityTransaction.commit();
	}
    public BranchAdmin fetchBranchAdmin(String email) {
        try {
            Query query = entityManager.createQuery("SELECT p FROM BranchAdmin p WHERE p.email = :email");
            query.setParameter("email", email);
            return (BranchAdmin) query.getSingleResult(); 
        } catch (Exception e) {
            System.out.println("No BranchAdmin found with email: " + email);
            return null;
        }
    }
	private static BranchDao dao;
	
	public static BranchDao getBranchDao() {
		if(dao ==null) {
			dao =new BranchDao();
		}
		return dao;
	}
	
}
