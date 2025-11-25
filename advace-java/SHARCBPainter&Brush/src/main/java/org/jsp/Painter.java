package org.jsp;

public class Painter {
	private int id;
	private String name;
	private Brush brush;
	public Painter(int id, String name, Brush brush) {
		super();
		this.id = id;
		this.name = name;
		this.brush = brush;
	}
	@Override
	public String toString() {
		return "Painter [id=" + id + ", name=" + name + ", brush=" + brush + "]";
	}
	
}
