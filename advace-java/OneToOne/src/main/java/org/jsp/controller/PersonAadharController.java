package org.jsp.controller;

import org.jsp.dao.PersonAadharDao;
import org.jsp.dto.AadharCard;
import org.jsp.dto.Person;

public class PersonAadharController {
	public static void main(String[] args) {
		AadharCard aadharCard=new AadharCard();
		aadharCard.setAadharNumber(72834758947l);
		aadharCard.setAddress("nkd");
		
		Person person=new Person();
		person.setId(2);
		person.setName("sachin");
		person.setEmail("sachin@gmail.com");
		person.setPassword("sachin123");
		person.setAadharCard(aadharCard);
		 
		PersonAadharDao dao=new PersonAadharDao();
//		dao.savePerson(person);
//		dao.updatePerson(person);
//		dao.deletePerson(1);
//		dao.fetchPerson(1);
		dao.fetchPerson("indu@gmail.com");
	}
}
