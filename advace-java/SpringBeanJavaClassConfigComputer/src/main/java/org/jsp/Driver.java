package org.jsp;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {
	public static void main(String[] args) {
		ApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class);
		Computer computer1=(Computer)context.getBean("b1");
		Computer computer2=(Computer)context.getBean("b2");
		System.out.println(computer1);
		System.out.println(computer2);
	}
}
