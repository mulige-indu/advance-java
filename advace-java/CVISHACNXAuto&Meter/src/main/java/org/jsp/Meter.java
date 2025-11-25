package org.jsp;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Meter {
	private int id;
	private String name;
	@Override
	public String toString() {
		return "Meter [id=" + id + ", name=" + name + "]";
	}
	public Meter(@Value("1")int id,@Value("20km") String name) {
		super();
		this.id = id;
		this.name = name;
	}

	
}
