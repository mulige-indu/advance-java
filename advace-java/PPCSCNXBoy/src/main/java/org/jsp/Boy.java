package org.jsp;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component
public class Boy {
	@Value("1")
	private int id;
	@Value("sachin")
	private String name;
	
	@PostConstruct
	public void sayHi() {
		System.out.println("i❤u");
	}
	@PreDestroy
	public void sayBye() {
		System.out.println("sweetdreams");
	}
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
	@Override
	public String toString() {
		return "Boy [id=" + id + ", name=" + name + "]";
	}
	
}
