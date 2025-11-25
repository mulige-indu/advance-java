package org.jsp.controller;

import org.jsp.dao.PersonAadharDao;
import org.jsp.dto.AadharCard;
import org.jsp.dto.Person;

public class PersonAadharController {
	public static void main(String[] args) {
		Person person=new Person();
		AadharCard aadharCard=new AadharCard();
		aadharCard.setAadharNumber(172870578l);
		aadharCard.setAddress("gra");
		
		person.setId(4);
		person.setName("kindu");
		person.setEmail("kindu@gmail.com");
		person.setPassword("kindu123");
		 
		PersonAadharDao dao=new PersonAadharDao();
//		dao.saveAadharCard(aadharCard);
//		dao.fetchAadharCard(72834758947l);
//		dao.savePerson(person);
//		dao.updatePerson(person);
//		dao.deletePerson(2);
//		dao.fetchPerson(1);
//		dao.fetchPerson("indu@gmail.com");
		
//		case : 1 person has a aadhar
//		person.setAadharCard(aadharCard);
//		dao.savePerson(person);
		
//		case : 2 aadhar has a person
//		aadharCard.setPerson(person);
//		dao.saveAadharCard(aadharCard);
		
//		case : 3 person has aadhar and aadhar has person
//		person.setAadharCard(aadharCard);
//		aadharCard.setPerson(person);
//		dao.savePerson(person);
		
//		case : 4 aadhar has person and person has aadhar
		aadharCard.setPerson(person);
		person.setAadharCard(aadharCard);
		dao.saveAadharCard(aadharCard);
	}
}
