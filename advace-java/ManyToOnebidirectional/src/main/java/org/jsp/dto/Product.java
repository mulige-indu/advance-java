package org.jsp.dto;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;

@Entity
public class Product {
	@Id
	private int id;
	private String productName;
	private double cost;

	@ManyToOne(cascade = CascadeType.ALL)
	@JoinColumn(name="order_id")
	private Orderd order;
	
	@Override
	public String toString() {
		return "Product [id=" + id + ", productName=" + productName + ", cost=" + cost + ", order=" + order + "]";
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	public double getCost() {
		return cost;
	}
	public void setCost(double cost) {
		this.cost = cost;
	}

	public Orderd getOrderd() {
		return order;
	}

	public void setOrderd(Orderd orderd) {
		this.order = orderd;
	}
	
	
}
