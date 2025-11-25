package org.jsp.controller;

import java.util.ArrayList;
import java.util.List;

import org.jsp.dao.BuildingRoomsDao;
import org.jsp.dto.Building;
import org.jsp.dto.Rooms;

public class BuildingRoomsController {
	public static void main(String[] args) {
		BuildingRoomsDao dao=new BuildingRoomsDao();
		
		Rooms room1=new Rooms();
		room1.setName("sachin");
		room1.setNumber(101);
		
		Rooms room2=new Rooms();
		room2.setName("sachin");
		room2.setNumber(102);
		
		List<Rooms> rooms=new ArrayList<Rooms>();
		rooms.add(room1);
		rooms.add(room2);
		
		Building building=new Building();
		building.setId(1);
		building.setName("indu");
		
		dao.saveBuilding(building);
		dao.updateBuilding(building);
		dao.deleteBuilding(1);
		dao.fetchBuilding(1);
	}
}
