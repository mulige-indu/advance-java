package org.jsp;

public class Driver1 {
	private int id;
	private String bname;
	@Override
	public String toString() {
		return "Driver1 [id=" + id + ", bname=" + bname + "]";
	}
	public Driver1() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Driver1(int id, String bname) {
		super();
		this.id = id;
		this.bname = bname;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getBname() {
		return bname;
	}
	public void setBname(String bname) {
		this.bname = bname;
	}
	
	
}
