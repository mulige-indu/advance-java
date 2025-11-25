package org.jsp;

public class Chrome implements Browser{
	String name="chrome";

	@Override
	public void openBrowser() {
		System.out.println("Opening "+name);
	}

}
