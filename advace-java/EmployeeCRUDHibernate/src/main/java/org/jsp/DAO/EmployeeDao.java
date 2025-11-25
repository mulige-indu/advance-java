package org.jsp.DAO;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import org.jsp.DTO.Employee;

public class EmployeeDao {
	EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("emp");
	EntityManager entityManager=entityManagerFactory.createEntityManager();
	EntityTransaction entityTransaction=entityManager.getTransaction();
	public void save(Employee employee) {
		entityTransaction.begin();
		entityManager.persist(employee);
		entityTransaction.commit();
	}
	public void update(Employee employee) {
		entityTransaction.begin();
		entityManager.merge(employee);
		entityTransaction.commit();
	}
	public void delete(int id) {
		Employee employee= entityManager.find(Employee.class, id);
		if (employee!=null) {
			entityTransaction.begin();
			entityManager.remove(employee);
			entityTransaction.commit();
			System.out.println("Employee deleted");
		} else {
			System.out.println("Employee not found");
		}
	}
	public void fetch(int id) {
		Employee employee= entityManager.find(Employee.class, id);
		System.out.println(employee);
	}
	public void fetchall() {
		Query query= entityManager.createQuery("SELECT e FROM Employee e");
		List<Employee> employees=query.getResultList();
		for (Employee employee : employees) {
			System.out.println(employee);
		}
		
	}
}
