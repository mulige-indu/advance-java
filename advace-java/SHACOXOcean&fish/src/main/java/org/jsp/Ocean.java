package org.jsp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Ocean {
	@Value("1")
	private int id;
	@Value("indu")
	private String name;
	@Value("hyd")
	private String address;
	@Autowired
	private Fish fish;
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
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public Fish getFish() {
		return fish;
	}
	public void setFish(Fish fish) {
		this.fish = fish;
	}
	@Override
	public String toString() {
		return "Ocean [id=" + id + ", name=" + name + ", address=" + address + ", fish=" + fish + "]";
	}
	
}
