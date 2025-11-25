package org.jsp;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {
	public static void main(String[] args) {
//		Loose Coupling IOC
		ApplicationContext context=new ClassPathXmlApplicationContext("factory.xml");
		Factory factory=(Factory) context.getBean("factory");
		System.out.println(factory);
	}
}