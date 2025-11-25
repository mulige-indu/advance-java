package org.jsp.dto;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

@Entity
public class Students {
	@Id
	private int id;
	private String Sname;
	private long phoneNum;
	
	@ManyToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "trainer")
	private Trainer trainer;
	
	
	@Override
	public String toString() {
		return "Students [id=" + id + ", Sname=" + Sname + ", phoneNum=" + phoneNum + ", trainer=" + trainer + "]";
	}
	public Trainer getTrainer() {
		return trainer;
	}
	public void setTrainer(Trainer trainer) {
		this.trainer = trainer;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getSname() {
		return Sname;
	}
	public void setSname(String sname) {
		Sname = sname;
	}
	public long getPhoneNum() {
		return phoneNum;
	}
	public void setPhoneNum(long phoneNum) {
		this.phoneNum = phoneNum;
	}
}
