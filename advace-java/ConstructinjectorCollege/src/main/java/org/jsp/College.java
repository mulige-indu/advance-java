package org.jsp;

public class College {
	private int id;
	private String name;
	public College(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	@Override
	public String toString() {
		return "College [id=" + id + ", name=" + name + "]";
	}
	
}
