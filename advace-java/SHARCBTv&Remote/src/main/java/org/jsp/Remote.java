package org.jsp;

public class Remote {
	private int id;
	private int price;
	@Override
	public String toString() {
		return "Remote [id=" + id + ", price=" + price + "]";
	}
	public Remote(int id, int price) {
		super();
		this.id = id;
		this.price = price;
	}
}
