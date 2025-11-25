package org.jsp;

public class Event {
	private int id;
	private String name;
	private Venue venue;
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
	public Venue getVenue() {
		return venue;
	}
	public void setVenue(Venue venue) {
		this.venue = venue;
	}
	@Override
	public String toString() {
		return "Event [id=" + id + ", name=" + name + ", venue=" + venue + "]";
	}
	
}
