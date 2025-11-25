package org.jsp;

import java.util.List;

public class Job {
	private int id;
	private String name;
	private List<String> conditions;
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
	public List<String> getConditions() {
		return conditions;
	}
	public void setConditions(List<String> conditions) {
		this.conditions = conditions;
	}
	@Override
	public String toString() {
		return "Job [id=" + id + ", name=" + name + ", conditions=" + conditions + "]";
	}
	
}
