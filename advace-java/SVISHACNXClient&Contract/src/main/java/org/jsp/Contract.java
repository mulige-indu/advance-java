package org.jsp;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Contract {
	private int id;
	private String name;
	@Override
	public String toString() {
		return "Contract [id=" + id + ", name=" + name + "]";
	}
	public int getId() {
		return id;
	}
	@Value("1")
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	@Value("5 days Contract")
	public void setName(String name) {
		this.name = name;
	}
	
}
