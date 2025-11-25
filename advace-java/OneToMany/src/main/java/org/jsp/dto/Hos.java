package org.jsp.dto;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;

@Entity
public class Hos {
	@Id
	private int id;
	private String name;
	
	@OneToMany(cascade = CascadeType.ALL)
	private List<Deparments> deparments;

	@Override
	public String toString() {
		return "Hos [id=" + id + ", name=" + name + ", deparments=" + deparments + "]";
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

	public List<Deparments> getDeparments() {
		return deparments;
	}

	public void setDeparments(List<Deparments> deparments) {
		this.deparments = deparments;
	}

	
}
