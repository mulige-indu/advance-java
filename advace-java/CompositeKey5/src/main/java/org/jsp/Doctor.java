package org.jsp;

import javax.persistence.EmbeddedId;
import javax.persistence.Entity;

@Entity
public class Doctor {
	private String address;
	@EmbeddedId
	private Patient patient;
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public Patient getPatient() {
		return patient;
	}
	public void setPatient(Patient patient) {
		this.patient = patient;
	}
	
}
