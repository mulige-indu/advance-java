package org.jsp;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {
	public static void main(String[] args) {
//		Student s=new Student();
//		s.setId(1);  Tight Coupling
		
//		Loose Coupling IOC
		ApplicationContext context=new ClassPathXmlApplicationContext("restaurant.xml");
		Restaurant restaurant=(Restaurant) context.getBean("restaurant");
		System.out.println(restaurant);
	}
}
