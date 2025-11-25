package org.jsp.controller;

import java.util.ArrayList;
import java.util.List;

import org.jsp.dao.HospitalPatientDao;
import org.jsp.dao.ProductOrderDao;
import org.jsp.dto.Hospital;
import org.jsp.dto.Orderd;
import org.jsp.dto.Patient;
import org.jsp.dto.Product;

public class HospitalPatientController {
	public static void main(String[] args) {
		HospitalPatientDao dao=new HospitalPatientDao();
		
		Patient patient1=new Patient();
		patient1.setId(1);
		patient1.setName("indu");
		
		Patient patient2=new Patient();
		patient2.setId(2);
		patient2.setName("shiva");
		
		Patient patient3=new Patient();
		patient3.setId(3);
		patient3.setName("geetha");
		
		List<Patient> patients=new ArrayList<Patient>();
		patients.add(patient1);
		patients.add(patient2);
		patients.add(patient3);
		
		Hospital hospital=new Hospital();
		hospital.setId(101);
		hospital.setName("sachin");
		hospital.setPatients(patients);
		
		patient1.setHospital(hospital);
		patient2.setHospital(hospital);
		patient3.setHospital(hospital);
		
		dao.saveHospital(hospital);
//		dao.updateHospital(hospital);
//		dao.deleteHospital(1);
//		dao.fetchHospital(1);
	}
}
