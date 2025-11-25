package org.jsp;

public class Train {
	private int id;
	private String name;
	private Track track;
	public Train(int id, String name, Track track) {
		super();
		this.id = id;
		this.name = name;
		this.track = track;
	}
	@Override
	public String toString() {
		return "Train [id=" + id + ", name=" + name + ", track=" + track + "]";
	}
	
}
