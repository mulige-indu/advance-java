package org.jsp.controlar;

import org.jsp.DAO.LibraryDao;
import org.jsp.DTO.Libaray;

public class LibraryControlar {

	public static void main(String[] args) {
		LibraryDao dao=new LibraryDao();
		Libaray libaray=new Libaray();
		libaray.setLid(1);
		libaray.setLname("indu");
		libaray.setLemail("indu@gmail.com");
		libaray.setLpassword("indu123");
		dao.save(libaray);
//		dao.update(libaray);
//		dao.delete(2);
//		dao.fetch(1);
//		dao.fetchall();
	}
}
