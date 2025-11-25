package org.jsp.controlar;

import org.jsp.DAO.EmployeeDao;
import org.jsp.DTO.Employee;

public class EmployeeControlar {

	public static void main(String[] args) {
		EmployeeDao dao=new EmployeeDao();
		Employee employee=new Employee();
		employee.setEid(2);
		employee.setEname("sachin");
		employee.setEemail("sachin@gmail.com");
		employee.setEpassword("sachin123");
//		dao.save(employee);
//		dao.update(employee);
//		dao.delete(2);
//		dao.fetch(1);
		dao.fetchall();
	}
}
