package org.jsp;

public class Payment {
	private int id;
	private String mode;
	@Override
	public String toString() {
		return "Payment [id=" + id + ", mode=" + mode + "]";
	}
	public Payment(int id, String mode) {
		super();
		this.id = id;
		this.mode = mode;
	}
	
}
