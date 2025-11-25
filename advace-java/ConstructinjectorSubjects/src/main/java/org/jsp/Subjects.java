package org.jsp;

public class Subjects {
	private int id;
	private String name;
	@Override
	public String toString() {
		return "Subjects [id=" + id + ", name=" + name + "]";
	}
	public Subjects(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	
}
