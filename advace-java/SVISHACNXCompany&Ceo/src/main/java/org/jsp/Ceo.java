package org.jsp;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Ceo {
	private int id;
	private String name;
	@Override
	public String toString() {
		return "Ceo [id=" + id + ", name=" + name + "]";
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
	@Value("name")
	public void setName(String name) {
		this.name = name;
	}
	
}
