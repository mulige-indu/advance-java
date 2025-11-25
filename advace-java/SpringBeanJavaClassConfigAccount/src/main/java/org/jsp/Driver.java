package org.jsp;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {
	public static void main(String[] args) {
		ApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class);
		Account account1=(Account)context.getBean("b1");
		Account account2=(Account)context.getBean("b2");
		System.out.println(account1);
		System.out.println(account2);
	}
}
