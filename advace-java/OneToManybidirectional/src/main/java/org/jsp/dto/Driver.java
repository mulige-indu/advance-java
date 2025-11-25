package org.jsp.dto;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;

@Entity
public class Driver {
	@Id
	private int id;
	private String name;
	
	@OneToMany(cascade = CascadeType.ALL)
	private List<Cars> cars;

	@Override
	public String toString() {
		return "Driver [id=" + id + ", name=" + name + ", cars=" + cars + "]";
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

	public List<Cars> getCars() {
		return cars;
	}

	public void setCars(List<Cars> cars) {
		this.cars = cars;
	}
	
}
