package org.jsp.controller;

import org.jsp.dao.StudentAddressDao;
import org.jsp.dto.Address;
import org.jsp.dto.Student;

public class StudentAddressController{
	public static void main(String[] args) {
		Address address=new Address();
		address.setAddress("16-2-147 Anand Nagar");
		address.setPin(500036);
		address.setState("Telangana");
		
		Student student=new Student();
		student.setId(1);
		student.setName("indu");
		student.setEmail("indu@gmail.com");
		student.setPassword("indu123");
		student.setAddress(address);
		
		StudentAddressDao dao=new StudentAddressDao();
		dao.savePerson(student);
	}
}
