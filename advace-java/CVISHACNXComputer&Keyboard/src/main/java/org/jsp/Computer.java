package org.jsp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Computer {
	private int id;
	private String name;
	private Keyboard keyboard;
	@Override
	public String toString() {
		return "Computer [id=" + id + ", name=" + name + ", keyboard=" + keyboard + "]";
	}
	public Computer(@Value("1") int id,@Value("hp") String name,@Autowired Keyboard keyboard) {
		super();
		this.id = id;
		this.name = name;
		this.keyboard = keyboard;
	}
	
}
