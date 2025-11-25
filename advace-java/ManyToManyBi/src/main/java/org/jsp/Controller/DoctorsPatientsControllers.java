package org.jsp.Controller;

import java.util.ArrayList;
import java.util.List;

import org.jsp.dao.DoctorsPatientsDao;
import org.jsp.dto.Doctors;
import org.jsp.dto.Patients;

public class DoctorsPatientsControllers {
	public static void main(String[] args) {
		DoctorsPatientsDao dao=new DoctorsPatientsDao();
		
		Doctors doctor1=new Doctors();
		doctor1.setName("indu");
		Doctors doctor2=new Doctors();
		doctor2.setName("sachin");
		
		List<Doctors> doctors=new ArrayList<Doctors>();
		doctors.add(doctor1);
		doctors.add(doctor2);
		
		Patients patient1=new Patients();
		patient1.setName("mindu");
		patient1.setDoctors(doctors);
		Patients patient2=new Patients();
		patient2.setName("ksachin");
		patient2.setDoctors(doctors);
		
		List<Patients> patients=new ArrayList<Patients>();
		patients.add(patient1);
		patients.add(patient2);
		
		doctor1.setPatients(patients);
		doctor2.setPatients(patients);
		
		dao.saveDoctors(doctor1);
		dao.saveDoctors(doctor2);
	}
}
