package org.jsp;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
	@Bean(name ="b1")
	public Library library1() {
		Library library=new Library();
		library.setId(1);
		library.setName("indu");
		return library;
	}
	@Bean(name ="b2")
	public Library library2() {
		Library library=new Library(2,"sachin");
		return library;
	}
}
