package org.jsp.controller;

import java.util.ArrayList;
import java.util.List;

import org.jsp.dao.DoctorsPatientsDao;
import org.jsp.dto.Doctors;
import org.jsp.dto.Patients;

public class DoctorsPatientsController {
	public static void main(String[] args) {
		DoctorsPatientsDao dao=new DoctorsPatientsDao();
		
		Patients patient1=new Patients();
		patient1.setBname("indu");
		Patients patient2=new Patients();
		patient2.setBname("moon");
		
		List<Patients> patients=new ArrayList<Patients>();
		patients.add(patient1);
		patients.add(patient2);
		
		Doctors doctor1=new Doctors();
		doctor1.setName("sachin");
		doctor1.setPatients(patients);
		Doctors doctor2=new Doctors();
		doctor2.setName("ksachin");
		doctor2.setPatients(patients);
		
		dao.savevDoctors(doctor1);
		dao.savevDoctors(doctor2);
	}
}
