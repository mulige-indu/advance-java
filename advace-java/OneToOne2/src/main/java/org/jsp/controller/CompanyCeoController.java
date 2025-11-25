package org.jsp.controller;

import org.jsp.dao.CompanyCeoDao;
import org.jsp.dto.Ceo;
import org.jsp.dto.Company;

public class CompanyCeoController{
	public static void main(String[] args) {
		Ceo ceo=new Ceo();
		ceo.setId(1);
		ceo.setName("sai");
		
		 Company company=new Company();
		 company.setAddress("mlk");
		 company.setName("indu");
		 company.setCeo(ceo);
		
		CompanyCeoDao dao=new CompanyCeoDao();
		dao.saveCompay(company);
		dao.updateCompany(company);
		dao.deleteCompany(1);
		dao.fetchCompany(1);
	}
}
