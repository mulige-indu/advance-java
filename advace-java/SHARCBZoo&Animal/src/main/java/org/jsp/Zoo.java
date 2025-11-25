package org.jsp;

public class Zoo {
	private int id;
	private String name;
	private Animal animal;
	public Zoo(int id, String name, Animal animal) {
		super();
		this.id = id;
		this.name = name;
		this.animal = animal;
	}
	@Override
	public String toString() {
		return "Zoo [id=" + id + ", name=" + name + ", animal=" + animal + "]";
	}
	
}
