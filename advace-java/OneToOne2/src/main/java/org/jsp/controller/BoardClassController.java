package org.jsp.controller;

import org.jsp.dao.BoardClassDao;
import org.jsp.dao.CompanyCeoDao;
import org.jsp.dto.Board;
import org.jsp.dto.Ceo;
import org.jsp.dto.Class1;
import org.jsp.dto.Company;

public class BoardClassController{
	public static void main(String[] args) {
		Class1 class1=new Class1();
		class1.setName("hg");
		class1.setNum(354);
		
		Board board=new Board();
		board.setSize(2);
		board.setClass1(class1);
		
		BoardClassDao dao=new BoardClassDao();
		dao.saveBoard(board);
		dao.updateBoard(board);
		dao.deleteBoard(2);
		dao.fetchBoard(2);
	}
}
