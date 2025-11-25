package org.jsp.DTO;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Mobile {
	@Id
	private int mid;
	private String mbrand;
	private int mprice;
	private int mram;
	public int getMid() {
		return mid;
	}
	public void setMid(int mid) {
		this.mid = mid;
	}
	public String getMbrand() {
		return mbrand;
	}
	public void setMbrand(String mbrand) {
		this.mbrand = mbrand;
	}
	public int getMprice() {
		return mprice;
	}
	public void setMprice(int mprice) {
		this.mprice = mprice;
	}
	public int getMram() {
		return mram;
	}
	public void setMram(int mram) {
		this.mram = mram;
	}
	@Override
	public String toString() {
		return "Mobile [mid=" + mid + ", mbrand=" + mbrand + ", mprice=" + mprice + ", mram=" + mram + "]\n";
	}
	
}
