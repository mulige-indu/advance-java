package org.jsp;

public class GetBrowser {
	public Browser createBrowser(String type) {
		switch (type) {
		case "chrome": return new Chrome();
		case "brave": return new Brave();
		case "edge": return new MSEdge();
		default: return null;
		}
	}
}
