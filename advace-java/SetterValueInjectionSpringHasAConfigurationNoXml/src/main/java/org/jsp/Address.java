package org.jsp;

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
	@Value("101")
	public void setId(int id) {
		this.id = id;
	}
	public int getStreetno() {
		return streetno;
	}
	@Value("16")
	public void setStreetno(int streetno) {
		this.streetno = streetno;
	}
	public String getLandmark() {
		return landmark;
	}
	@Value("punjagutta")
	public void setLandmark(String landmark) {
		this.landmark = landmark;
	}
	public String getCity() {
		return city;
	}
	@Value("hyd")
	public void setCity(String city) {
		this.city = city;
	}
	@Override
	public String toString() {
		return "Address [id=" + id + ", streetno=" + streetno + ", landmark=" + landmark + ", city=" + city + "]";
	}
	
	
}
