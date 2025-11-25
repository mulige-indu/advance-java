package org.jsp;

public class MSEdge implements Browser{
	String name="msedge";
	
	@Override
	public void openBrowser() {
		System.out.println("Opening "+name);
	}

}
