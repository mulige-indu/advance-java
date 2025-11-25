package org.jsp;

import javax.persistence.EmbeddedId;
import javax.persistence.Entity;

@Entity
public class Rooms {
	private String name;
	@EmbeddedId
	private Buliding  buliding;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Buliding getBuliding() {
		return buliding;
	}
	public void setBuliding(Buliding buliding) {
		this.buliding = buliding;
	}
	
}
