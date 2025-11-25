package org.jsp.controller;

import org.jsp.dao.BoardClassDao;
import org.jsp.dao.CompanyCeoDao;
import org.jsp.dao.PenRefileDao;
import org.jsp.dto.Board;
import org.jsp.dto.Ceo;
import org.jsp.dto.Class1;
import org.jsp.dto.Company;
import org.jsp.dto.Pen;
import org.jsp.dto.Refile;

public class PenRefileController{
	public static void main(String[] args) {
		Refile refile=new Refile();
		refile.setNum(1);
		Pen pen=new Pen();
		pen.setColor("red");
		pen.setRefile(refile);
		
		
		PenRefileDao dao=new PenRefileDao();
		dao.savePen(pen);
		dao.updatePen(pen);
		dao.deletePen(1);
		dao.fetctpen(1);
	}
}
