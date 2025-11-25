package org.jsp;

import java.util.List;

public class Laptop {
	private int id;
	private int price;
	private List<String> types;
	
	public Laptop(int id, int price, List<String> types) {
		super();
		this.id = id;
		this.price = price;
		this.types = types;
	}

	@Override
	public String toString() {
		return "Laptop [id=" + id + ", price=" + price + ", types=" + types + "]";
	}
	
}
