package org.jsp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Teacher {
	private int id;
	private String name;
	private Timetable timetable;
	@Override
	public String toString() {
		return "Teacher [id=" + id + ", name=" + name + ", timetable=" + timetable + "]";
	}
	public Teacher(@Value("1") int id,@Value("indu") String name,@Autowired Timetable timetable) {
		super();
		this.id = id;
		this.name = name;
		this.timetable = timetable;
	}
	
}
