package org.jsp.controller;

import java.util.ArrayList;
import java.util.List;

import org.jsp.dao.PersonPhonesDao;
import org.jsp.dao.StudentsTrainerDao;
import org.jsp.dto.Person;
import org.jsp.dto.Phones;
import org.jsp.dto.Students;
import org.jsp.dto.Trainer;

public class PresonPhonesController {
	public static void main(String[] args) {
		PersonPhonesDao dao=new PersonPhonesDao();
		
		Phones phone1=new Phones();
		phone1.setPhoneNum(7642784427l);
		phone1.setPname("vivo");
		
		Phones phone2=new Phones();
		phone2.setPhoneNum(76427843567l);
		phone2.setPname("iphone");
		
		List<Phones> phones=new ArrayList<Phones>();
		phones.add(phone1);
		phones.add(phone2);
		
		Person person=new Person();
		person.setId(1);
		person.setName("indu");
		person.setPhones(phones);
		
		dao.savePerson(person);
		dao.updatePerson(person);
		dao.deletePerson(1);
		dao.fetchPerson(1);
	}
}
