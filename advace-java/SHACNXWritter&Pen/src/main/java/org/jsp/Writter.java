package org.jsp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Writter {
	@Value("1")
	private int id;
	@Value("indu")
	private String name;
	@Autowired
	private Pen pen;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Pen getPen() {
		return pen;
	}
	public void setPen(Pen pen) {
		this.pen = pen;
	}
	@Override
	public String toString() {
		return "Writter [id=" + id + ", name=" + name + ", pen=" + pen + "]";
	}
	
}
