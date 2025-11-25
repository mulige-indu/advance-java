package org.jsp.dto;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;

@Entity
public class Student {
	@Id
	private long phone;
	private String name;
	
	@OneToOne(cascade = CascadeType.ALL,mappedBy = "student")
	
	private Idcard idcard;

	public long getPhone() {
		return phone;
	}

	public void setPhone(long phone) {
		this.phone = phone;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Idcard getIdcard() {
		return idcard;
	}

	public void setIdcard(Idcard idcard) {
		this.idcard = idcard;
	}

	@Override
	public String toString() {
		return "Student [phone=" + phone + ", name=" + name + ", idcard=" + idcard + "]";
	}
	
	
}
