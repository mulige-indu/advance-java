package org.jsp.dto;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;


@Entity
public class Boyfriend {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	private int bid;
	@Column(name ="t_name",nullable = false,unique = true)
	private String name;
	
	@ManyToMany(cascade = CascadeType.ALL)
	@JoinTable(joinColumns = @JoinColumn(name="bid"),inverseJoinColumns = @JoinColumn(name = "gid"))
	private List<Girlfriend> girlfriends;

	public int getBid() {
		return bid;
	}

	public void setBid(int bid) {
		this.bid = bid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public List<Girlfriend> getGirlfriends() {
		return girlfriends;
	}

	public void setGirlfriends(List<Girlfriend> girlfriends) {
		this.girlfriends = girlfriends;
	}
	
}
