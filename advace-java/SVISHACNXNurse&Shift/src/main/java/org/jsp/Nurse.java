package org.jsp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Nurse {
	private int id;
	private String name;
	private Shift shift;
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
	@Value("indu")
	public void setName(String name) {
		this.name = name;
	}
	public Shift getShift() {
		return shift;
	}
	@Autowired
	public void setShift(Shift shift) {
		this.shift = shift;
	}
	@Override
	public String toString() {
		return "Nurse [id=" + id + ", name=" + name + ", shift=" + shift + "]";
	}
	
	
}
