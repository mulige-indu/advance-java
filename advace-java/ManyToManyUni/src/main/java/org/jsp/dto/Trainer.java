package org.jsp.dto;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToMany;

@Entity
public class Trainer {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	private int tid;
	private String tname;
	
	@ManyToMany(cascade = CascadeType.ALL)
	private List<Student> students;

	public int getTid() {
		return tid;
	}

	public void setTid(int tid) {
		this.tid = tid;
	}

	public String getTname() {
		return tname;
	}

	public void setTname(String tname) {
		this.tname = tname;
	}

	public List<Student> getStudents() {
		return students;
	}

	public void setStudents(List<Student> students) {
		this.students = students;
	}

	@Override
	public String toString() {
		return "Trainer [tid=" + tid + ", tname=" + tname + ", students=" + students + "]";
	}
	
	
	
}
