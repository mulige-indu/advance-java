package org.jsp;

import java.util.List;

public class Mobile {
	private int id;
	private String name;
	private List<Integer> numbers;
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
	public List<Integer> getNumbers() {
		return numbers;
	}
	public void setNumbers(List<Integer> numbers) {
		this.numbers = numbers;
	}
	@Override
	public String toString() {
		return "Mobile [id=" + id + ", name=" + name + ", numbers=" + numbers + "]";
	}
	
}
