package org.jsp.dto;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToMany;

@Entity
public class Girlfriend {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	private int gid;
	private String name;
	
	@ManyToMany(cascade = CascadeType.ALL,mappedBy = "girlfriends")
	private List<Boyfriend> boyfriends;

	public int getGid() {
		return gid;
	}

	public void setGid(int gid) {
		this.gid = gid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public List<Boyfriend> getBoyfriends() {
		return boyfriends;
	}

	public void setBoyfriends(List<Boyfriend> boyfriends) {
		this.boyfriends = boyfriends;
	}

	@Override
	public String toString() {
		return "Grilfriend [gid=" + gid + ", name=" + name + ", boyfriends=" + boyfriends + "]";
	}

	
}
