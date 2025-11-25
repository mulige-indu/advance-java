package org.jsp.dto;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToOne;

@Entity
public class Pen {
	@Id
	private String color;

	@OneToOne (cascade = CascadeType.ALL)
	private Refile refile;

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public Refile getRefile() {
		return refile;
	}

	public void setRefile(Refile refile) {
		this.refile = refile;
	}

	@Override
	public String toString() {
		return "Pen [color=" + color + ", refile=" + refile + "]";
	}
	
	
	
	
}
