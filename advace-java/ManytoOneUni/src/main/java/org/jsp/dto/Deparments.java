package org.jsp.dto;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToOne;

@Entity
public class Deparments {
	@Id
	private int number ;
	private String name;
	
	@ManyToOne(cascade = CascadeType.ALL)
	private Hos hos;
	
	public int getNumber() {
		return number;
	}
	public void setNumber(int number) {
		this.number = number;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Hos getHos() {
		return hos;
	}
	public void setHos(Hos hos) {
		this.hos = hos;
	}
	@Override
	public String toString() {
		return "Deparments [number=" + number + ", name=" + name + ", hos=" + hos + "]";
	}
	
	
}
