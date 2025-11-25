package org.jsp;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Timetable {
	private int id;
	private String name;
	public Timetable(@Value("1") int id,@Value("indu") String name) {
		super();
		this.id = id;
		this.name = name;
	}
	@Override
	public String toString() {
		return "Timetable [id=" + id + ", name=" + name + "]";
	}
	
}
