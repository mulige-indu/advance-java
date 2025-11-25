package org.jsp;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
	@Bean(name ="b1")
	public Driver1 driver1() {
		Driver1 driver=new Driver1();
		driver.setId(1);
		driver.setBname("indu");
		return driver;
	}
	@Bean(name ="b2")
	public Driver1 bike2() {
		Driver1 driver=new Driver1(2,"sachin");
		return driver;
	}
}
