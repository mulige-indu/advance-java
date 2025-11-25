package org.jsp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class School {
	@Value("1")
	private int id;
	@Value("indu")
	private String name;
	@Autowired
	private Principal principal;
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
	public Principal getPrincipal() {
		return principal;
	}
	public void setPrincipal(Principal principal) {
		this.principal = principal;
	}
	@Override
	public String toString() {
		return "School [id=" + id + ", name=" + name + ", principal=" + principal + "]";
	}
	
}
