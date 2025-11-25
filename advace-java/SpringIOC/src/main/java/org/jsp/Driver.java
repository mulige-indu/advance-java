package org.jsp;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {
public static void main(String[] args) {
//	Student s = new Student();              Tight Coupling
//	s.setId(1);
	
//	Loose Coupling IOC
	ApplicationContext context=new ClassPathXmlApplicationContext("student.xml");
		
}		
}