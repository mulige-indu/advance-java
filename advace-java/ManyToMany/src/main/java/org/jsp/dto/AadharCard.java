package org.jsp.dto;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class AadharCard {
	@Id
	private long aadharNumber;
	private String address;
	@Override
	public String toString() {
		return "AadharCard [aadharNumber=" + aadharNumber + ", address=" + address + "]";
	}
	public long getAadharNumber() {
		return aadharNumber;
	}
	public void setAadharNumber(long aadharNumber) {
		this.aadharNumber = aadharNumber;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	
}
