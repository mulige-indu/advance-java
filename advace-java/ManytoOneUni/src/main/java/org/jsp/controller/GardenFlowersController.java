//package org.jsp.controller;
//
//import java.util.ArrayList;
//import java.util.List;
//
//import org.jsp.dao.GardenFlowersDao;
//import org.jsp.dto.Flowers;
//import org.jsp.dto.Garden;
//
//public class GardenFlowersController {
//	public static void main(String[] args) {
//		GardenFlowersDao dao=new GardenFlowersDao();
//		
//		Flowers flower1=new Flowers();
//		flower1.setName("rose");
//		flower1.setNumber(1);
//		
//		Flowers flower2=new Flowers();
//		flower2.setName("lily");
//		flower2.setNumber(2);
//		
//		List<Flowers> flowers=new ArrayList<Flowers>();
//		flowers.add(flower1);
//		flowers.add(flower2);
//		
//		Garden garden=new Garden();
//		garden.setId(101);
//		garden.setName("park");
//		garden.setFlowers(flowers);
//		
//		dao.saveDriver(garden);
//		dao.updateDriver(garden);
//		dao.deleteDriver(1);
//		dao.fetchDriver(1);
//	}
//}
