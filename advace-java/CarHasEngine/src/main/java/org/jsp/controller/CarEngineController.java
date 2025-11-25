package org.jsp.controller;

import org.jsp.dao.CarEngineDao;
import org.jsp.dto.Car;
import org.jsp.dto.Engine;

public class CarEngineController {
	public static void main(String[] args) {
		Car car=new Car();
		car.setBrand("bmw");
		car.setCarnum(22);
		car.setPrice(338987);
		
		Engine engine =new Engine();
		engine.setEnum(122);
		engine.setRunning(true);
		
		CarEngineDao dao =new CarEngineDao();
		
		// case : 1 car has engine
//		car.setEngine(engine);
//		dao.saveCar(car);
//		dao.updateCar(car);
//		dao.deleteCar(1);
//		dao.fetchCar(1);
		
		//case : 2 engine has car
		engine.setCar(car);
		dao.saveEngine(engine);
	}
}
