package org.jsp;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {
	public static void main(String[] args) {
//		Student s=new Student();
//		s.setId(1);  Tight Coupling
		
//		Loose Coupling IOC
		ApplicationContext context=new ClassPathXmlApplicationContext("medicines.xml");
		Medicines medicines=(Medicines) context.getBean(Medicines.class);
		System.out.println(medicines);
	}
}
