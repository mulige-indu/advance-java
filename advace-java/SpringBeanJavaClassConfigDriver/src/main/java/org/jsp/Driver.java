package org.jsp;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {
	public static void main(String[] args) {
		ApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class);
		Driver1 driver1=(Driver1)context.getBean("b1");
		Driver1 driver2=(Driver1)context.getBean("b2");
		System.out.println(driver1);
		System.out.println(driver2);
	}
}
