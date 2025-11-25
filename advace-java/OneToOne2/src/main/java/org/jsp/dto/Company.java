package org.jsp.dto;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToOne;

@Entity
public class Company {
	@Id
	private String name;
	private String address;
	
	
	@OneToOne (cascade = CascadeType.ALL)
	private Ceo ceo;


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


	public Ceo getCeo() {
		return ceo;
	}


	public void setCeo(Ceo ceo) {
		this.ceo = ceo;
	}


	@Override
	public String toString() {
		return "Company [name=" + name + ", address=" + address + ", ceo=" + ceo + "]";
	}

	
}
