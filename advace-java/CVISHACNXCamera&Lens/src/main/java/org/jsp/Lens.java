package org.jsp;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Lens {
	private int id;
	private String name;
	@Override
	public String toString() {
		return "Lens [id=" + id + ", name=" + name + "]";
	}
	public Lens(@Value("1")int id,@Value("indu") String name) {
		super();
		this.id = id;
		this.name = name;
	}

	
}
