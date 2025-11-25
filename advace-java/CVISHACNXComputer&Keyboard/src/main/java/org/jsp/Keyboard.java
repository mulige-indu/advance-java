package org.jsp;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Keyboard {
	private int id;
	private String keys;
	@Override
	public String toString() {
		return "Keyboard [id=" + id + ", keys=" + keys + "]";
	}
	public Keyboard(@Value("1") int id,@Value("34") String keys) {
		super();
		this.id = id;
		this.keys = keys;
	}
	
}
