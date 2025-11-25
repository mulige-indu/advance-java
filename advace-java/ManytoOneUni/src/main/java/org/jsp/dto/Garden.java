//package org.jsp.dto;
//
//import java.util.List;
//
//import javax.persistence.CascadeType;
//import javax.persistence.Entity;
//import javax.persistence.Id;
//import javax.persistence.ManyToOne;
//
//@Entity
//public class Garden {
//	@Id
//	private int id;
//	private String name;
//	
//	@ManyToOne(cascade = CascadeType.ALL)
//	private List<Flowers> flowers;
//
//	
//
//	@Override
//	public String toString() {
//		return "Garden [id=" + id + ", name=" + name + ", flowers=" + flowers + "]";
//	}
//
//	public List<Flowers> getFlowers() {
//		return flowers;
//	}
//
//	public void setFlowers(List<Flowers> flowers) {
//		this.flowers = flowers;
//	}
//
//	public int getId() {
//		return id;
//	}
//
//	public void setId(int id) {
//		this.id = id;
//	}
//
//	public String getName() {
//		return name;
//	}
//
//	public void setName(String name) {
//		this.name = name;
//	}
//
//	
//	
//}
