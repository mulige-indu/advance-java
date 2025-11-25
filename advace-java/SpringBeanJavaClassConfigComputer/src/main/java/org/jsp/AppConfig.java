package org.jsp;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
	@Bean(name ="b1")
	public Computer computer1() {
		Computer computer=new Computer();
		computer.setId(1);
		computer.setName("hp");
		return computer;
	}
	@Bean(name ="b2")
	public Computer computer2() {
		Computer computer=new Computer(2,"dell");
		return computer;
	}
}
