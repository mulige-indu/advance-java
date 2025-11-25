package org.jsp;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {
	public static void main(String[] args) {
		ApplicationContext context=new ClassPathXmlApplicationContext("girl.xml");
		Girl girl=(Girl) context.getBean(Girl.class);
		System.out.println(girl);
	}
}
