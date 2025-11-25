package org.jsp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Body {
	@Value("101")
	private int id;
	@Value("brain,head,etc")
	private String parts;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getParts() {
		return parts;
	}
	public void setParts(String parts) {
		this.parts = parts;
	}
	@Override
	public String toString() {
		return "Body [id=" + id + ", parts=" + parts + "]";
	}
	
	
}
