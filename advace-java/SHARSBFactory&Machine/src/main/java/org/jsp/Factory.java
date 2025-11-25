package org.jsp;

public class Factory {
	private int id;
	private String name;
	private Machine machine;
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
	public Machine getMachine() {
		return machine;
	}
	public void setMachine(Machine machine) {
		this.machine = machine;
	}
	@Override
	public String toString() {
		return "Factory [id=" + id + ", name=" + name + ", machine=" + machine + "]";
	}
	
}
