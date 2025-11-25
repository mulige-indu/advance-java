package org.jsp;

public class Computer {
	private int id;
	private String name;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	@Override
	public String toString() {
		return "Computer [id=" + id + ", name=" + name + "]";
	}
	public Computer(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	public Computer() {
		super();
		// TODO Auto-generated constructor stub
	}
	
}
