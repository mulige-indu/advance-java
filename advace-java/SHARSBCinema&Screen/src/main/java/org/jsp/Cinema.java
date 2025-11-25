package org.jsp;

public class Cinema {
	private int id;
	private String name;
	private Screen screen;
	@Override
	public String toString() {
		return "Cinema [id=" + id + ", name=" + name + ", screen=" + screen + "]";
	}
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
	public Screen getScreen() {
		return screen;
	}
	public void setScreen(Screen screen) {
		this.screen = screen;
	}
	
}
