package org.jsp;

public class Track {
	private int id;
	private int number;
	@Override
	public String toString() {
		return "Track [id=" + id + ", number=" + number + "]";
	}
	public Track(int id, int number) {
		super();
		this.id = id;
		this.number = number;
	}
}
