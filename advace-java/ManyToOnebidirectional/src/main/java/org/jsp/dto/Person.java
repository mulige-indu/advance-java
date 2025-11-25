package org.jsp.dto;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;

@Entity
public class Person {
	@Id
	private int id;
	private String Name;
	
	@OneToMany(cascade = CascadeType.ALL,mappedBy = "person")
	private List<Phones> phones;

	@Override
	public String toString() {
		return "Person [id=" + id + ", Name=" + Name + ", phones=" + phones + "]";
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return Name;
	}

	public void setName(String name) {
		Name = name;
	}

	public List<Phones> getPhones() {
		return phones;
	}

	public void setPhones(List<Phones> phones) {
		this.phones = phones;
	}

	
}
