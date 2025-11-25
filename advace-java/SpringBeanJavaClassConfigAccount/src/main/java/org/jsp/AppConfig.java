package org.jsp;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
	@Bean(name ="b1")
	public Account account1() {
		Account account=new Account();
		account.setId(1);
		account.setName("saving");
		return account;
	}
	@Bean(name ="b2")
	public Account account2() {
		Account account=new Account(2,"zero");
		return account;
	}
}
