package org.jsp;

import java.util.List;

public class Bank {
	private int id;
	private String name;
	private List<String> accounts;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public List<String> getAccounts() {
		return accounts;
	}
	public void setAccounts(List<String> accounts) {
		this.accounts = accounts;
	}
	@Override
	public String toString() {
		return "Bank [id=" + id + ", name=" + name + ", accounts=" + accounts + "]";
	}
	
}
