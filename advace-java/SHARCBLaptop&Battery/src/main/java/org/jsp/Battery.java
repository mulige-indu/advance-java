package org.jsp;

public class Battery {
	private int id;
	private int price;
	@Override
	public String toString() {
		return "Battery [id=" + id + ", price=" + price + "]";
	}
	public Battery(int id, int price) {
		super();
		this.id = id;
		this.price = price;
	}
	
}
