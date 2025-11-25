package org.jsp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Mobile {
	private int id;
	private String brandname;
	private int ram;
	
	public Mobile(@Value("1") int id, @Value("vivo")String brandname,@Value("2") int ram) {
		super();
		this.id = id;
		this.brandname = brandname;
		this.ram = ram;
	}
	@Override
	public String toString() {
		return "Mobile [id=" + id + ", brandname=" + brandname + ", ram=" + ram + "]";
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getBrandname() {
		return brandname;
	}
	public void setBrandname(String brandname) {
		this.brandname = brandname;
	}
	public int getRam() {
		return ram;
	}
	public void setRam(int ram) {
		this.ram = ram;
	}
	
}
