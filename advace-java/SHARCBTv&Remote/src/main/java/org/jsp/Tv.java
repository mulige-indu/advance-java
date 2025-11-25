package org.jsp;

public class Tv {
	private int id;
	private String name;
	private Remote remote;
	public Tv(int id, String name, Remote remote) {
		super();
		this.id = id;
		this.name = name;
		this.remote = remote;
	}
	@Override
	public String toString() {
		return "Tv [id=" + id + ", name=" + name + ", Remote=" + remote + "]";
	}
	
}
