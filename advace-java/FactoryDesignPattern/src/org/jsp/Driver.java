package org.jsp;

public class Driver {
	public static void main(String[] args) {
		GetBrowser browser=new GetBrowser();
		Browser b=browser.createBrowser("chrome");
		
		if (b!=null) {
			b.openBrowser();
		} else {
			System.out.println("No browser availble");
		}
	}
}
