package org.jsp;

public class Address {
	private int id;
	private int streetNo;
	private String LandMark;
	private String City;
	
	public Address(int id, int streetNo, String landMark, String city) {
		super();
		this.id = id;
		this.streetNo = streetNo;
		LandMark = landMark;
		City = city;
	}
	@Override
	public String toString() {
		return "Address [id=" + id + ", streetNo=" + streetNo + ", LandMark=" + LandMark + ", City=" + City + "]";
	}
}
