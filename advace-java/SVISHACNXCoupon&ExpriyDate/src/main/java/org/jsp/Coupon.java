package org.jsp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Coupon {
	private int id;
	private String name;
	private ExpriyDate expriyDate;
	public int getId() {
		return id;
	}
	@Value("1")
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	@Value("gpay")
	public void setName(String name) {
		this.name = name;
	}
	public ExpriyDate getExpriyDate() {
		return expriyDate;
	}
	@Autowired
	public void setExpriyDate(ExpriyDate expriyDate) {
		this.expriyDate = expriyDate;
	}
	@Override
	public String toString() {
		return "Coupon [id=" + id + ", name=" + name + ", expriyDate=" + expriyDate + "]";
	}
	
}
