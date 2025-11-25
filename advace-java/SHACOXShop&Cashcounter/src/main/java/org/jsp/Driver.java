package org.jsp;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {
	public static void main(String[] args) {
		ApplicationContext context=new ClassPathXmlApplicationContext("shop.xml");
		Shop shop=(Shop) context.getBean(Shop.class);
		System.out.println(shop);
	}
}
