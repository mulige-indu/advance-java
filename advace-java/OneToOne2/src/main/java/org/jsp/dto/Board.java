package org.jsp.dto;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToOne;

@Entity
public class Board {
	@Id
	private int size;
	
	@OneToOne (cascade = CascadeType.ALL)
	private Class1 class1;

	@Override
	public String toString() {
		return "Board [size=" + size + ", class1=" + class1 + "]";
	}

	public int getSize() {
		return size;
	}

	public void setSize(int size) {
		this.size = size;
	}

	public Class1 getClass1() {
		return class1;
	}

	public void setClass1(Class1 class1) {
		this.class1 = class1;
	}

		
}
