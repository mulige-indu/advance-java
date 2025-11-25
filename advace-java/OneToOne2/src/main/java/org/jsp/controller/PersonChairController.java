package org.jsp.controller;

import org.jsp.dao.CompanyCeoDao;
import org.jsp.dao.PresonChairDao;
import org.jsp.dto.Ceo;
import org.jsp.dto.Chair;
import org.jsp.dto.Company;
import org.jsp.dto.Person;

public class PersonChairController{
	public static void main(String[] args) {
		Chair chair =new Chair();
		chair.setSize(101);
		Person person=new Person();
		person.setId(1);
		person.setChair(chair);
		
		PresonChairDao dao=new PresonChairDao();
		dao.savePerson(person);
		dao.updatePerson(person);
		dao.deleteperson(1);
		dao.fetchperson(1);
	}
}
