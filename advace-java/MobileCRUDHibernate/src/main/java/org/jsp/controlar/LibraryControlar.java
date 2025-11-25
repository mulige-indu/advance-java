package org.jsp.controlar;

import org.jsp.DAO.MobileDao;
import org.jsp.DTO.Mobile;

public class LibraryControlar {

	public static void main(String[] args) {
		MobileDao dao=new MobileDao();
		Mobile mobile=new Mobile();
		mobile.setMid(1);
		mobile.setMbrand("vivo");
		mobile.setMprice(24362);
		mobile.setMram(2);
//		dao.save(mobile);
//		dao.update(mobile);
//		dao.delete(2);
//		dao.fetch(1);
		dao.fetchall();
	}
}
