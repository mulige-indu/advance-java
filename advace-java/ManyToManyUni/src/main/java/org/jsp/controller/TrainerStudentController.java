package org.jsp.controller;

import java.util.ArrayList;
import java.util.List;

import org.jsp.dao.TrainerStudentDao;
import org.jsp.dto.Student;
import org.jsp.dto.Trainer;

public class TrainerStudentController {
	public static void main(String[] args) {
		TrainerStudentDao dao=new TrainerStudentDao();
		
		Student student1=new Student();
		student1.setSname("Moon");
		Student student2=new Student();
		student2.setSname("Indu");
		
		List<Student> students=new ArrayList<Student>();
		students.add(student2);
		students.add(student1);
		
		Trainer trainer1=new Trainer();
		trainer1.setTname("pavan");
		trainer1.setStudents(students);
		
		Trainer trainer2=new Trainer();
		trainer2.setTname("perm");
		trainer2.setStudents(students);
		
		dao.savevTrainer(trainer1);
		dao.savevTrainer(trainer2);
	}
}
