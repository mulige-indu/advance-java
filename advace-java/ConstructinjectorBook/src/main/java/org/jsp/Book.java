package org.jsp;

public class Book {
	private int id;
	private String name;
	@Override
	public String toString() {
		return "Book [id=" + id + ", name=" + name + "]";
	}
	public Book(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	
}
