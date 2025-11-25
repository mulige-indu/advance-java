package org.jsp.dto;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToOne;

@Entity
public class AadharCard {
	@Id
	private long aadharNumber;
	private String address;
	
	@OneToOne(cascade = CascadeType.ALL,mappedBy = "aadharCard")
	private Person person;
	
	
	@Override
	public String toString() {
		return "AadharCard [aadharNumber=" + aadharNumber + ", address=" + address + ", person=" + person + "]";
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
	public Person getPerson() {
		return person;
	}
	public void setPerson(Person person) {
		this.person = person;
	}
	
}
