package org.jsp.controller;

import org.jsp.dao.StudentIdCardDAO;
import org.jsp.dto.Idcard;
import org.jsp.dto.Student;

public class StudentIdCardController {
	public static void main(String[] args) {
		Idcard idcard=new Idcard();
		idcard.setAddress("nkd");
		idcard.setId(2);
		
		Student student=new Student();
		student.setPhone(492262656l);
		student.setName("sachin");
		student.setIdcard(idcard);
		idcard.setStudent(student);
		
		StudentIdCardDAO dao=new StudentIdCardDAO();
		dao.saveStudent(student);
		
	}
}
