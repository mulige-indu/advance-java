package org.jsp;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
	@Bean(name ="b1")
	public Exam exam1() {
		Exam exam=new Exam();
		exam.setId(1);
		exam.setName("maths");
		return exam;
	}
	@Bean(name ="b2")
	public Exam exam2() {
		Exam exam=new Exam(2,"telugu");
		return exam;
	}
}
