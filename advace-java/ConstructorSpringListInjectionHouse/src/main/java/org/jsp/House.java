package org.jsp;

import java.util.List;

public class House {
	private int id;
	private String name;
	private List<String> rooms;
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
	public List<String> getRooms() {
		return rooms;
	}
	public void setRooms(List<String> rooms) {
		this.rooms = rooms;
	}
	@Override
	public String toString() {
		return "House [id=" + id + ", name=" + name + ", rooms=" + rooms + "]";
	}
	public House(int id, String name, List<String> rooms) {
		super();
		this.id = id;
		this.name = name;
		this.rooms = rooms;
	}
	
	
}
