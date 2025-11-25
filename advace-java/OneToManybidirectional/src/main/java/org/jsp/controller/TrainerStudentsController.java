package org.jsp.controller;

import java.util.ArrayList;
import java.util.List;

import org.jsp.dao.StudentsTrainerDao;
import org.jsp.dto.Students;
import org.jsp.dto.Trainer;

public class TrainerStudentsController {
	public static void main(String[] args) {
		StudentsTrainerDao dao=new StudentsTrainerDao();
		
		Students students1=new Students();
		students1.setId(1);
		students1.setSname("indu");
		students1.setPhoneNum(62465762472l);
		
		Students students2=new Students();
		students2.setId(2);
		students2.setSname("sachin");
		students2.setPhoneNum(6246562472l);
		
		List<Students> students=new ArrayList<Students>();
		students.add(students1);
		students.add(students2);
		
		Trainer trainer=new Trainer();
		trainer.setId(101);
		trainer.setName("sir");
		trainer.setStudents(students);
		
		students1.setTrainer(trainer);
		students2.setTrainer(trainer);
		
		dao.saveTrainer(trainer);
		dao.updateTrainer(trainer);
		dao.deleteTrainer(1);
		dao.fetch(1);
	}
}
