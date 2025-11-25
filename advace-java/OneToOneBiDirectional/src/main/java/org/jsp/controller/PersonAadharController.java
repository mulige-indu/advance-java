package org.jsp.controller;

import org.jsp.dao.PersonAadharDao;
import org.jsp.dto.AadharCard;
import org.jsp.dto.Person;

public class PersonAadharController {
	public static void main(String[] args) {
		AadharCard aadharCard=new AadharCard();
		aadharCard.setAadharNumber(94725547348l);
		aadharCard.setAddress("mlk");
		
		
		Person person=new Person();
		person.setId(1);
		person.setName("indu");
		person.setEmail("indu@gmail.com");
		person.setPassword("indu123");
		person.setAadharCard(aadharCard);
		aadharCard.setPerson(person);
		 
		PersonAadharDao dao=new PersonAadharDao();
		dao.savePerson(person);
//		dao.updatePerson(person);
//		dao.deletePerson(1);
//		dao.fetchPerson(1);
//		dao.fetchPerson("indu@gmail.com");
//		dao.fetchAadharCard(94725547348l);
	}
}
