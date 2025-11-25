package org.jsp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Client {
	private int id;
	private String name;
	private Contract contract;
	public int getId() {
		return id;
	}
	@Value("1")
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	@Value("eco")
	public void setName(String name) {
		this.name = name;
	}
	public Contract getContract() {
		return contract;
	}
	@Autowired
	public void setContract(Contract contract) {
		this.contract = contract;
	}
	@Override
	public String toString() {
		return "Client [id=" + id + ", name=" + name + ", contract=" + contract + "]";
	}
	
}
