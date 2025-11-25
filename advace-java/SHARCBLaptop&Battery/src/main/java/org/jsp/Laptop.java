package org.jsp;

public class Laptop {
	private int id;
	private String name;
	private Battery battery;
	public Laptop(int id, String name, Battery battery) {
		super();
		this.id = id;
		this.name = name;
		this.battery = battery;
	}
	@Override
	public String toString() {
		return "Laptop [id=" + id + ", name=" + name + ", battery=" + battery + "]";
	}
	
}
