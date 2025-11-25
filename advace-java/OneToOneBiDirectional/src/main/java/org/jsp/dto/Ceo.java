package org.jsp.dto;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToOne;

@Entity
public class Ceo {
	@Id
	private int id;
	private String name;
	
	@OneToOne(cascade = CascadeType.ALL,mappedBy = "ceo")
	private Company company;
	
	
	@Override
	public String toString() {
		return "Ceo [id=" + id + ", name=" + name + ", company=" + company + "]";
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
	public Company getCompany() {
		return company;
	}
	public void setCompany(Company company) {
		this.company = company;
	}
	
	
	
}
