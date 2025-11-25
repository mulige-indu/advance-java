package org.jsp;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {
	public static void main(String[] args) {
		ApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class);
		Hotel hotel=(Hotel) context.getBean(Hotel.class);
		System.out.println(hotel);
		
		AnnotationConfigApplicationContext ac=(AnnotationConfigApplicationContext) context;
		ac.close();
	}
}