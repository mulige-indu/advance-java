package org.jsp;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {
	public static void main(String[] args) {
		ApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class);
//		Bike bike=context.getBean(Bike.class);
		Bike bike1=(Bike)context.getBean("b1");
		Bike bike2=(Bike)context.getBean("b2");
		System.out.println(bike1);
		System.out.println(bike2);
	}
}
