package org.jsp;

public class X {
	String x_name="Snake";
	
	static X x;
	
	private X(String name) {
		this.x_name=name;
	}
	
	public static X getObject(String name) {
		if(x==null) {
			x=new X(name);
		}
		return x;
	}
}
