package org.jsp;

import java.util.List;

public class Airport {
	private int id;
	private String name;
	private List<String> aeroplane;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public List<String> getAeroplane() {
		return aeroplane;
	}
	public void setAeroplane(List<String> aeroplane) {
		this.aeroplane = aeroplane;
	}
	@Override
	public String toString() {
		return "Airport [id=" + id + ", name=" + name + ", aeroplane=" + aeroplane + "]";
	}
	
	
}
