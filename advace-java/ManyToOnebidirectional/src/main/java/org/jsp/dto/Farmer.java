package org.jsp.dto;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;

@Entity
public class Farmer {
	@Id
	private int id;
	private String name;
	
	@OneToMany(cascade = CascadeType.ALL,mappedBy = "farmer")
	private List<Fields> fields;

	@Override
	public String toString() {
		return "Farmer [id=" + id + ", name=" + name + ", fields=" + fields + "]";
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

	public List<Fields> getFields() {
		return fields;
	}

	public void setFields(List<Fields> fields) {
		this.fields = fields;
	}
}
