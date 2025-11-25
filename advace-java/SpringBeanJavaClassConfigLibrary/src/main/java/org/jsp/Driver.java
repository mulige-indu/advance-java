package org.jsp;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {
	public static void main(String[] args) {
		ApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class);
		Library library1=(Library)context.getBean("b1");
		Library library2=(Library)context.getBean("b2");
		System.out.println(library1);
		System.out.println(library2);
	}
}
