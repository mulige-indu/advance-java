package org.jsp;

import java.util.List;

public class Chocolate {
	private int id;
	private int price;
	private List<String> types;
	@Override
	public String toString() {
		return "Chocolate [id=" + id + ", price=" + price + ", types=" + types + "]";
	}
	public Chocolate(int id, int price, List<String> types) {
		super();
		this.id = id;
		this.price = price;
		this.types = types;
	}
	
}
