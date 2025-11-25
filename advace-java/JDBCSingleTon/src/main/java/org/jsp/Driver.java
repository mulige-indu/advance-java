package org.jsp;

public class Driver {
	public static void main(String[] args) {
		X x1=X.getObject("Cobra");
		X x2=X.getObject("Python");
		
		System.out.println(x1.x_name);
		System.out.println(x2.x_name);
	}
}
