package org.jsp.controller;

import java.util.ArrayList;
import java.util.List;

import org.jsp.dao.DriverCarsDao;
import org.jsp.dao.ProductOrderDao;
import org.jsp.dto.Cars;
import org.jsp.dto.Driver;
import org.jsp.dto.Orderd;
import org.jsp.dto.Product;

public class DriverCarsController {
	public static void main(String[] args) {
		DriverCarsDao dao=new DriverCarsDao();
		
		Cars car1=new Cars();
		car1.setName("tata");
		car1.setNumber(1);
		
		Cars car2=new Cars();
		car2.setName("aodi");
		car2.setNumber(2);
		List<Cars> cars=new ArrayList<Cars>();
		cars.add(car1);
		cars.add(car2);
		
		Driver driver=new Driver();
		driver.setId(101);
		driver.setName("sachin");
		driver.setCars(cars);
		
		dao.saveDriver(driver);
		dao.updateDriver(driver);
		dao.deleteDriver(1);
		dao.fetchDriver(1);
	}
}
