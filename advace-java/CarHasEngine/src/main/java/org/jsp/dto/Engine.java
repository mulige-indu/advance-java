package org.jsp.dto;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToOne;

@Entity
public class Engine {
	@Id
	private int Enum;
	private boolean Running;
	
	@OneToOne (cascade = CascadeType.ALL)
	private Car car;
	
	public int getEnum() {
		return Enum;
	}
	public void setEnum(int enum1) {
		Enum = enum1;
	}
	public boolean isRunning() {
		return Running;
	}
	public void setRunning(boolean running) {
		Running = running;
	}
	
	public Car getCar() {
		return car;
	}
	public void setCar(Car car) {
		this.car = car;
	}
	@Override
	public String toString() {
		return "Engine [Enum=" + Enum + ", Running=" + Running + ", car=" + car + "]";
	}
	
	
}
