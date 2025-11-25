package org.jsp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Board {
	@Value("1")
	private int id;
	@Value("white")
	private String name;
	@Autowired
	private Marker marker;
	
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
	
	public Marker getMarker() {
		return marker;
	}
	public void setMarker(Marker marker) {
		this.marker = marker;
	}
	@Override
	public String toString() {
		return "Board [id=" + id + ", name=" + name + ", marker=" + marker + "]";
	}
	
}
