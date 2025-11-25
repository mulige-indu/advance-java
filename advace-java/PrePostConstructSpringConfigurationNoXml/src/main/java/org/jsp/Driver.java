package org.jsp;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {
	public static void main(String[] args) {
		ApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class);
		Student student=(Student) context.getBean(Student.class);
		System.out.println(student);
		
		AnnotationConfigApplicationContext ac=(AnnotationConfigApplicationContext) context;
		ac.close();
	}
}

//SpringHasAConfigurationOneXML
//SpringHasAConfigurationNoXML
//SetterValueInjectionSpringHasAConfigurationNoXML
//ConstructorValueInjectionSpringHasAConfigurationNoXML
//PrePostConstructoSpringConfigurationNoXML