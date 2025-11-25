package org.jsp;

import javax.persistence.EmbeddedId;
import javax.persistence.Entity;

@Entity
public class Exam {
	private String name;
	@EmbeddedId
	private Marks marks;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Marks getMarks() {
		return marks;
	}
	public void setMarks(Marks marks) {
		this.marks = marks;
	}
	
}
