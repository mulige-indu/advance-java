package org.jsp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Project {
	private int id;
	private String name;
	private Manager manager;
	@Override
	public String toString() {
		return "Project [id=" + id + ", name=" + name + ", manager=" + manager + "]";
	}
	public Project(@Value("1")int id,@Value("project") String name,@Autowired Manager manager) {
		super();
		this.id = id;
		this.name = name;
		this.manager = manager;
	}
	
}
