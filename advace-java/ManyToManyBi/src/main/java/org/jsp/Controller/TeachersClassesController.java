package org.jsp.Controller;

import java.util.ArrayList;
import java.util.List;

import org.jsp.dao.TeachersClassesDao;
import org.jsp.dto.Classes;
import org.jsp.dto.Teachers;



public class TeachersClassesController {
	public static void main(String[] args) {
		TeachersClassesDao dao=new TeachersClassesDao();
		
		Teachers teacher1=new Teachers();
		teacher1.setName("indu");
		Teachers teacher2=new Teachers();
		teacher2.setName("sachin");
		
		List<Teachers> teachers=new ArrayList<Teachers>();
		teachers.add(teacher1);
		teachers.add(teacher2);
		
		Classes class1=new Classes();
		class1.setName("first");
		class1.setTeachers(teachers);
		Classes class2=new Classes();
		class2.setName("second");
		class2.setTeachers(teachers);
		
		List<Classes> classes=new ArrayList<Classes>();
		classes.add(class1);
		classes.add(class2);
		
		teacher1.setClasses(classes);
		teacher2.setClasses(classes);
		
//		case 1
//		teacher1.setClasses(classes);
//		teacher2.setClasses(classes);
//		dao.saveTeachers(teacher1);
//		dao.saveTeachers(teacher2);
		
//		case 2
//		class1.setTeachers(teachers);
//		class2.setTeachers(teachers);
//		dao.saveClasses(class1);
//		dao.saveClasses(class2);
		
//		case 3
//		teacher1.setClasses(classes);
//		teacher2.setClasses(classes);
//		class1.setTeachers(teachers);
//		class2.setTeachers(teachers);
//		
//		dao.saveTeachers(teacher1);
//		dao.saveTeachers(teacher2);
		
//		case 4
		
		class1.setTeachers(teachers);
		class2.setTeachers(teachers);
		teacher1.setClasses(classes);
		teacher2.setClasses(classes);
		dao.saveClasses(class1);
		dao.saveClasses(class2);
		
	}
}
