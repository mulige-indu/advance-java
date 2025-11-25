package org.jsp;

public class Address {
	private int id;
	private int streetNo;
	private String LandMark;
	private String City;
	@Override
	public String toString() {
		return "Address [id=" + id + ", streetNo=" + streetNo + ", LandMark=" + LandMark + ", City=" + City + "]";
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getStreetNo() {
		return streetNo;
	}
	public void setStreetNo(int streetNo) {
		this.streetNo = streetNo;
	}
	public String getLandMark() {
		return LandMark;
	}
	public void setLandMark(String landMark) {
		LandMark = landMark;
	}
	public String getCity() {
		return City;
	}
	public void setCity(String city) {
		City = city;
	}
	
	
}
