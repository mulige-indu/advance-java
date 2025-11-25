package org.jsp;

import java.util.List;

public class CarDriver {
	private int id;
	private String name;
	private List<String> cars;
	@Override
	public String toString() {
		return "CarDriver [id=" + id + ", name=" + name + ", cars=" + cars + "]";
	}
	public CarDriver(int id, String name, List<String> cars) {
		super();
		this.id = id;
		this.name = name;
		this.cars = cars;
	}
	
}
