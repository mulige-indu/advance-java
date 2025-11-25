package org.jsp;

public class Exam {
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
		return "Exam [id=" + id + ", name=" + name + "]";
	}
	public Exam(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	public Exam() {
		super();
		// TODO Auto-generated constructor stub
	}
	
}
