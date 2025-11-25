package org.jsp;

public class Driver {

	public static void main(String[] args) {
//		Student student=new Student();
//		student.setId(101);                            tight coupling
//		student.setName("indu");
//        student.setEmail("indu@gmail.com");
//        student.setPassword("indu123");
//        student.setAddress("hyd");
//		
//		//Loose Coupling IOC
		ApplicationContext context =new ClassPathXmlApplicationContext("student.xml"); //xml name
		Student student=(Student) context.getBean("student1"); //id in xml
		System.out.println(student);
	
	}

}