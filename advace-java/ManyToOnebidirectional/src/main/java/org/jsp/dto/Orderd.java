package org.jsp.dto;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;

@Entity
public class Orderd {
	@Id
	private int id;
	private String paymentMode;
	
	@OneToMany(cascade = CascadeType.ALL,mappedBy = "order")
	private List<Product> products;

	
	@Override
	public String toString() {
		return "Orderd [id=" + id + ", paymentMode=" + paymentMode + ", products=" + products + "]";
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getPaymentMode() {
		return paymentMode;
	}

	public void setPaymentMode(String paymentMode) {
		this.paymentMode = paymentMode;
	}

	public List<Product> getProducts() {
		return products;
	}

	public void setProducts(List<Product> products) {
		this.products = products;
	}
	
	
}
