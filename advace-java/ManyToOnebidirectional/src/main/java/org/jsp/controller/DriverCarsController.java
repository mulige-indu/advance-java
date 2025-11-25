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
		driver.setId(102);
		driver.setName("sachin");
		
////		case 1
//		car1.setDriver(driver);
//		car2.setDriver(driver);
//		dao.saveCars(car2);
		
//		case 2
		driver.setCars(cars);
		dao.saveDriver(driver);
		
//		case 3
		driver.setCars(cars);
		car1.setDriver(driver);
		car2.setDriver(driver);
		dao.saveDriver(driver);
		
//		case 4
		car1.setDriver(driver);
		car2.setDriver(driver);
		driver.setCars(cars);
		dao.saveCars(car1);
		dao.saveCars(car2);
	}
}
