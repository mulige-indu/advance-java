package org.jsp.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import org.jsp.dto.Branch;
import org.jsp.dto.Customer;
import org.jsp.dto.Product;

public class BranchDao {
	private EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("seller_buyer");
	EntityManager entityManager= entityManagerFactory.createEntityManager();
	EntityTransaction entityTransaction=entityManager.getTransaction();
	
	
	private BranchDao() {
		
	}
	
	public void saveBranch(Branch branch) {
		entityTransaction.begin();
		entityManager.persist(branch);
		entityTransaction.commit();
	}
	public void updateBranch(Branch branch) {
		entityTransaction.begin();
		entityManager.merge(branch);
		entityTransaction.commit();
	}
	
	public Branch loginBranchEmail(String email) {
		Query query= entityManager.createQuery("Select u from Branch u where email=?1");
		query.setParameter(1, email);
		Branch branch=(Branch) query.getSingleResult();
		return branch;
	}
	
	public void deleteBranch(Branch branch) {
			
			entityTransaction.begin();
			Branch mbranch=entityManager.find(Branch.class, branch.getId());
			Query query=entityManager.createQuery("SELECT p FROM Product p WHERE p.branch.id =:id");
			query.setParameter("id", mbranch.getId());
			List<Product> products=query.getResultList();
			for (Product p: products) {
				p.setCustomer(null);
				p.setBranch(null);
				entityManager.remove(p);
			}
			entityManager.merge(mbranch);
			entityManager.remove(mbranch);
			entityTransaction.commit();
	}
	
	private static BranchDao dao;
	
	public static BranchDao getBranchDao() {
		if(dao ==null) {
			dao =new BranchDao();
		}
		return dao;
	}
	
//	===Customer====
	public void saveCustomer(Customer customer) {
		entityTransaction.begin();
		entityManager.persist(customer);
		entityTransaction.commit();
	}
	public void updateCustomer(Customer customer) {
		entityTransaction.begin();
		entityManager.merge(customer);
		entityTransaction.commit();
	}
	
	public Customer loginCustomerMail(String email) {
		Query query= entityManager.createQuery("Select u from Customer u where email=?1");
		query.setParameter(1, email);
		Customer customer=(Customer) query.getSingleResult();
		return customer;
	}
	
	public void deleteCustomer(Customer customer) {

		entityTransaction.begin();
		Customer mCustomer=entityManager.find(Customer.class, customer.getId());
		Query query=entityManager.createQuery("SELECT p FROM Product p WHERE p.customer.id =:id");
		query.setParameter("id", mCustomer.getId());
		List<Product> products=query.getResultList();
		for (Product p: products) {
			p.setCustomer(null);
			p.setBranch(null);
			entityManager.remove(p);
		}
		entityManager.merge(mCustomer);
		entityManager.remove(mCustomer);
		entityTransaction.commit();
	}
	
//	===Product===
	public void saveProduct(Product product) {
		entityTransaction.begin();
		entityManager.persist(product);
		entityTransaction.commit();
	}
	public void updateProduct(Product product) {
		entityTransaction.begin();
		entityManager.merge(product);
		entityTransaction.commit();
	}
	
	public Product fetchProduct(String name) {
		Query query= entityManager.createQuery("Select u from Product u where u.name= :name");
		query.setParameter("name", name);
		Product product=(Product) query.getSingleResult();
		return product;
	}
	
	public List<Product> fetchUnpurchasedProduct() {
		Query query =entityManager.createQuery("Select p from Product p where customer_id  IS NULL");
		return query.getResultList();
		 
	}
	public List<Product> fetchCustomerPurchased(int id) {
		Query query =entityManager.createQuery("Select p from Product p where customer_id =?1");
		query.setParameter(1, id);
		return query.getResultList();
		
	}
	public List<Product> fetchPurchasedProduct() {
		Query query =entityManager.createQuery("Select p from Product p where p.customer IS NOT NULL");
		return query.getResultList();
		
	}

	public void removeProduct(String name) {
		Query query= entityManager.createQuery("Select u from Product u where u.name= :name");
		query.setParameter("name", name);
		Product product=(Product) query.getSingleResult();
		entityTransaction.begin();
		entityManager.remove(product);
		entityTransaction.commit();
	}
	
	
	
	
	
	
	
	
	
	
	
}
