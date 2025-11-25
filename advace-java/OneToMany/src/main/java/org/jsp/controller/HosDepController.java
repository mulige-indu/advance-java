package org.jsp.controller;

import java.util.ArrayList;
import java.util.List;

import org.jsp.dao.HosDepDao;
import org.jsp.dao.PersonPhonesDao;
import org.jsp.dao.StudentsTrainerDao;
import org.jsp.dto.Deparments;
import org.jsp.dto.Hos;
import org.jsp.dto.Person;
import org.jsp.dto.Phones;
import org.jsp.dto.Students;
import org.jsp.dto.Trainer;

public class HosDepController {
	public static void main(String[] args) {
		HosDepDao dao=new HosDepDao();
		
		Deparments deparments1=new Deparments();
		deparments1.setName("jd");
		deparments1.setNumber(78687);
		
		
		Deparments deparments2=new Deparments();
		deparments2.setName("rw");
		deparments2.setNumber(732458687);
		
		List<Deparments> deparments=new ArrayList<Deparments>();
		
		Hos hos=new Hos();
		hos.setId(1);
		hos.setName("indu");
		hos.setDeparments(deparments);
		
		dao.saveHos(hos);
		dao.updateHos(hos);
		dao.deleteHos(1);
		dao.fetchHos(1);
	}
}
