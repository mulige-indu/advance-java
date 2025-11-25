package org.jsp.Controller;

import java.util.ArrayList;
import java.util.List;

import org.jsp.dao.TrainerStudentDao;
import org.jsp.dto.Student;
import org.jsp.dto.Trainer;

public class TrainerStudentController {
	public static void main(String[] args) {
		TrainerStudentDao dao=new TrainerStudentDao();
		
		Student student1=new Student();
		student1.setName("indu");
		Student student2=new Student();
		student2.setName("moon");
		List<Student> students=new ArrayList<Student>();
		students.add(student1);
		students.add(student2);
		
		Trainer trainer1=new Trainer();
		trainer1.setName("pavan");
		trainer1.setStudents(students);
		Trainer trainer2=new Trainer();
		trainer2.setName("prem");
		trainer2.setStudents(students);

		List<Trainer> trainers=new ArrayList<Trainer>();
		trainers.add(trainer1);
		trainers.add(trainer2);
		
		student1.setTrainers(trainers);
		student2.setTrainers(trainers);
		
		dao.saveTrainer(trainer1);
		dao.saveTrainer(trainer2);
	}
}
