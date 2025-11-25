package org.jsp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Company {
	private int id;
	private String name;
	private Ceo ceo;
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
	@Value("eco")
	public void setName(String name) {
		this.name = name;
	}
	public Ceo getCeo() {
		return ceo;
	}
	@Autowired
	public void setCeo(Ceo ceo) {
		this.ceo = ceo;
	}
	@Override
	public String toString() {
		return "Company [id=" + id + ", name=" + name + ", ceo=" + ceo + "]";
	}
	
}
