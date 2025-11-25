package org.jsp;

public class House {
	private int id;
	private String name;
	private Furniture furniture;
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
	public Furniture getFurniture() {
		return furniture;
	}
	public void setFurniture(Furniture furniture) {
		this.furniture = furniture;
	}
	@Override
	public String toString() {
		return "House [id=" + id + ", name=" + name + ", furniture=" + furniture + "]";
	}
	
}
