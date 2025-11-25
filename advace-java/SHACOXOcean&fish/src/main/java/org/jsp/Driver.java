package org.jsp;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {
	public static void main(String[] args) {
		ApplicationContext context=new ClassPathXmlApplicationContext("ocean.xml");
		Ocean ocean=(Ocean) context.getBean(Ocean.class);
		System.out.println(ocean);
	}
}
