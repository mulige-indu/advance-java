package org.jsp;

public class Brave implements Browser{
	String name="brave";
	
	@Override
	public void openBrowser() {
		System.out.println("Opening "+name);
	}

}
