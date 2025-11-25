package org.jsp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Address {
	private int id;
	private int streetno;
	private String landmark;
	private String city;
	public int getId() {
		return id;
	}
	
	public Address(@Value("101")int id,@Value("16") int streetno,@Value("punjagutta") String landmark,@Value("hyd") String city) {
		super();
		this.id = id;
		this.streetno = streetno;
		this.landmark = landmark;
		this.city = city;
	}

	
	public void setId(int id) {
		this.id = id;
	}
	public int getStreetno() {
		return streetno;
	}
	
	public void setStreetno(int streetno) {
		this.streetno = streetno;
	}
	public String getLandmark() {
		return landmark;
	}
	
	public void setLandmark(String landmark) {
		this.landmark = landmark;
	}
	public String getCity() {
		return city;
	}
	
	public void setCity(String city) {
		this.city = city;
	}
	@Override
	public String toString() {
		return "Address [id=" + id + ", streetno=" + streetno + ", landmark=" + landmark + ", city=" + city + "]";
	}
	
	
}
