//package org.jsp.dto;
//
//import javax.persistence.CascadeType;
//import javax.persistence.Entity;
//import javax.persistence.Id;
//import javax.persistence.ManyToOne;
//
//@Entity
//public class Flowers {
//	@Id
//	private int number ;
//	private String name;
//	
//	@ManyToOne(cascade = CascadeType.ALL)
//	private Garden garden;
//	
//	
//	@Override
//	public String toString() {
//		return "Flowers [number=" + number + ", name=" + name + ", garden=" + garden + "]";
//	}
//	public Garden getGarden() {
//		return garden;
//	}
//	public void setGarden(Garden garden) {
//		this.garden = garden;
//	}
//	public int getNumber() {
//		return number;
//	}
//	public void setNumber(int number) {
//		this.number = number;
//	}
//	public String getName() {
//		return name;
//	}
//	public void setName(String name) {
//		this.name = name;
//	}
//	
//	
//}
