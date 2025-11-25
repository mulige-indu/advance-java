package org.jsp.controller;

import java.util.ArrayList;
import java.util.List;

import org.jsp.dao.BuildingClassesDao;
import org.jsp.dao.ProductOrderDao;
import org.jsp.dto.Building;
import org.jsp.dto.Classes;
import org.jsp.dto.Orderd;
import org.jsp.dto.Product;

public class BuildingClassesController {
	public static void main(String[] args) {
		BuildingClassesDao dao=new BuildingClassesDao();
		
		Classes classes1=new Classes();
		classes1.setName("sai");
		classes1.setNumber(76776);
		
		Classes classes2=new Classes();
		classes2.setName("uye");
		classes2.setNumber(7697);
		
		List<Classes> classes=new ArrayList<Classes>();
		classes.add(classes1);
		classes.add(classes2);
		
		Building building=new Building();
		building.setId(1);
		building.setName("indu");
		building.setClasses(classes);
		
		classes1.setBuilding(building);
		classes2.setBuilding(building);
		
		dao.saveBuilding(building);
		dao.updateBuilding(building);
		dao.deleteBuilding(1);
		dao.fetchBuilding(1);
	}
}
