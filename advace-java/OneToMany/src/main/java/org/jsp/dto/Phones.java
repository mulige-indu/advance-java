package org.jsp.dto;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Phones {
	@Id
	private long phoneNum;
	private String Pname;
	@Override
	public String toString() {
		return "Phones [phoneNum=" + phoneNum + ", Pname=" + Pname + "]";
	}
	public long getPhoneNum() {
		return phoneNum;
	}
	public void setPhoneNum(long phoneNum) {
		this.phoneNum = phoneNum;
	}
	public String getPname() {
		return Pname;
	}
	public void setPname(String pname) {
		Pname = pname;
	}
	
}
