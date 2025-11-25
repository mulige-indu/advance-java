package org.jsp;

public class Animal {
	private int id;
	private String name;
	@Override
	public String toString() {
		return "Animal [id=" + id + ", name=" + name + "]";
	}
	public Animal(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	
}
