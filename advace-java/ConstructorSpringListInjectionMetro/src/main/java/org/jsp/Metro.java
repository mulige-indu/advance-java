package org.jsp;

import java.util.List;

public class Metro {
	private int id;
	private String name;
	private List<String> places;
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
	public List<String> getPlaces() {
		return places;
	}
	public void setPlaces(List<String> places) {
		this.places = places;
	}
	@Override
	public String toString() {
		return "Metro [id=" + id + ", name=" + name + ", places=" + places + "]";
	}
	public Metro(int id, String name, List<String> places) {
		super();
		this.id = id;
		this.name = name;
		this.places = places;
	}
	
}
