package org.jsp.controller;


import java.util.ArrayList;
import java.util.List;

import org.jsp.dao.FarmerFieldsDao;
import org.jsp.dao.ProductOrderDao;
import org.jsp.dto.Farmer;
import org.jsp.dto.Fields;
import org.jsp.dto.Orderd;
import org.jsp.dto.Product;

public class FarmerFieldsController {
	public static void main(String[] args) {
		FarmerFieldsDao dao=new FarmerFieldsDao();
		
		Fields field1=new Fields();
		field1.setId(1);
		field1.setPlaceName("mlk");
		
		Fields field2=new Fields();
		field2.setId(2);
		field2.setPlaceName("nkd");
		
		Fields field3=new Fields();
		field3.setId(3);
		field3.setPlaceName("wgr");
		
		List<Fields> fields=new ArrayList<Fields>();
		fields.add(field1);
		fields.add(field2);
		fields.add(field3);
		
		Farmer farmer=new Farmer();
		farmer.setId(101);
		farmer.setName("indu");
		farmer.setFields(fields);
		
		field1.setFarmer(farmer);
		field2.setFarmer(farmer);
		field3.setFarmer(farmer);
		
		dao.saveFarmer(farmer);
		dao.updateFarmer(farmer);
		dao.deleteFarmer(1);
		dao.fetchFarmer(1);
	}
}
