package org.jsp;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
	@Bean(name ="b1")
	public Bike bike1() {
		Bike bike=new Bike();
		bike.setId(1);
		bike.setBname("bmw");
		bike.setBmilage(2);
		bike.setBcolour("red");
		return bike;
	}
	@Bean(name ="b2")
	public Bike bike2() {
		Bike bike=new Bike(2,"Lambo","black",2);
		return bike;
	}
}
