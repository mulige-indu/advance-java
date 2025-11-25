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
public class Trainer {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	private int trainer_id;
	@Column(name ="t_name",nullable = false,unique = true)
	private String name;
	
	@ManyToMany(cascade = CascadeType.ALL)
	@JoinTable(joinColumns = @JoinColumn(name="trainer_id"),inverseJoinColumns = @JoinColumn(name = "student_id"))
	private List<Student> students;

	public int getTrainer_id() {
		return trainer_id;
	}

	public void setTrainer_id(int trainer_id) {
		this.trainer_id = trainer_id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public List<Student> getStudents() {
		return students;
	}

	public void setStudents(List<Student> students) {
		this.students = students;
	}

	@Override
	public String toString() {
		return "Trainer [trainer_id=" + trainer_id + ", name=" + name + ", students=" + students + "]";
	}
	
	
	
}
