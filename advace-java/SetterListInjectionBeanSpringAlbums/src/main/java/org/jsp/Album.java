package org.jsp;

import java.util.List;

public class Album {
	private int id;
	private String name;
	private List<String> photos;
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
	public List<String> getPhotos() {
		return photos;
	}
	public void setPhotos(List<String> photos) {
		this.photos = photos;
	}
	@Override
	public String toString() {
		return "Album [id=" + id + ", name=" + name + ", photos=" + photos + "]";
	}
	
}
