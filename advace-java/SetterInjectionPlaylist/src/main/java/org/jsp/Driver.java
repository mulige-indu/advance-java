package org.jsp;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {
	public static void main(String[] args) {
//		Loose Coupling IOC
		ApplicationContext context=new ClassPathXmlApplicationContext("playlist.xml");
		Playlist playlist=(Playlist) context.getBean("playlist");
		System.out.println(playlist);
	}
}
