package org.jsp.DTO;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Libaray {
	@Id
	private int lid;
	@Override
	public String toString() {
		return "Libaray [lid=" + lid + ", lname=" + lname + ", lemail=" + lemail + ", lpassword=" + lpassword + "]\n";
	}
	public int getLid() {
		return lid;
	}
	public void setLid(int lid) {
		this.lid = lid;
	}
	public String getLname() {
		return lname;
	}
	public void setLname(String lname) {
		this.lname = lname;
	}
	public String getLemail() {
		return lemail;
	}
	public void setLemail(String lemail) {
		this.lemail = lemail;
	}
	public String getLpassword() {
		return lpassword;
	}
	public void setLpassword(String lpassword) {
		this.lpassword = lpassword;
	}
	private String lname;
	private String lemail;
	private String lpassword;
	
}
