package org.jsp;

public class Bike {
	private int id;
	private String bname;
	private String bcolour;
	private int bmilage;
	
	@Override
	public String toString() {
		return "Bike [id=" + id + ", bname=" + bname + ", bcolour=" + bcolour + ", bmilage=" + bmilage + "]";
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
	public String getBcolour() {
		return bcolour;
	}
	public void setBcolour(String bcolour) {
		this.bcolour = bcolour;
	}
	public int getBmilage() {
		return bmilage;
	}
	public void setBmilage(int bmilage) {
		this.bmilage = bmilage;
	}
	
	public Bike(int id, String bname, String bcolour, int bmilage) {
		super();
		this.id = id;
		this.bname = bname;
		this.bcolour = bcolour;
		this.bmilage = bmilage;
	}
	public Bike() {
		super();
		// TODO Auto-generated constructor stub
	}
	
}
