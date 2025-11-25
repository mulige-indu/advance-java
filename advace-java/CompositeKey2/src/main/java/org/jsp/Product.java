package org.jsp;

import javax.persistence.EmbeddedId;
import javax.persistence.Entity;

@Entity
public class Product {
	private String address;
	@EmbeddedId
	private Order order;
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public Order getOrder() {
		return order;
	}
	public void setOrder(Order order) {
		this.order = order;
	}
	
}
