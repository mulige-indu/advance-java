package org.jsp;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

public class Driver {

	public static void main(String[] args) {
//		Student student=new Student();
//		student.setId(101);                            tight coupling
//		student.setName("indu");
//        student.setEmail("indu@gmail.com");
//        student.setPassword("indu123");
//        student.setAddress("hyd");
		
		//Loose Coupling IOC
//		ApplicationContext context =new ClassPathXmlApplicationContext("student.xml"); //xml name
//		Student student=(Student) context.getBean("student1"); //id in xml
//		System.out.println(student);
		
		Resource resource=new ClassPathResource("student.xml");
		BeanFactory factory=new XmlBeanFactory(resource);  
		Student student=factory.getBean(Student.class);
		System.out.println(student);
	
	
		
	}

}