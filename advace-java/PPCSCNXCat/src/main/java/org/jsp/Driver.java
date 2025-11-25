package org.jsp;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {
	public static void main(String[] args) {
		ApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class);
		Cat cat=(Cat) context.getBean(Cat.class);
		System.out.println(cat);
		
		AnnotationConfigApplicationContext ac=(AnnotationConfigApplicationContext) context;
		ac.close();
	}
}