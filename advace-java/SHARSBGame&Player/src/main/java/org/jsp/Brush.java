package org.jsp;

public class Brush {
	private int id;
	private int price;
	@Override
	public String toString() {
		return "Brush [id=" + id + ", price=" + price + "]";
	}
	public Brush(int id, int price) {
		super();
		this.id = id;
		this.price = price;
	}
	
}
