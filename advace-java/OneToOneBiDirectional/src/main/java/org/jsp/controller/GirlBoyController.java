package org.jsp.controller;

import org.jsp.dao.GirlBoyDao;
import org.jsp.dto.Boy;
import org.jsp.dto.Girl;

public class GirlBoyController{
	public static void main(String[] args) {
		Boy boy=new Boy();
		boy.setEmail("boy");
		boy.setId(101);
		boy.setName("indu");
		boy.setPassword("jhadlkjh");
		Girl girl=new Girl();
		girl.setId(1);
		girl.setEmail("girl");
		girl.setPassword("girl");
		girl.setPassword("ahfdkljd");
		girl.setBoy(boy);
		boy.setGirl(girl);
		
		GirlBoyDao dao=new GirlBoyDao();
		dao.saveGirl(girl);
		dao.updateGirl(girl);
		dao.deleteGirl(1);
		dao.fetchGirl(1);
	}
}
