package org.jsp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Auto {
	private int id;
	private String name;
	private Meter meter;
	@Override
	public String toString() {
		return "Auto [id=" + id + ", name=" + name + ", meter=" + meter + "]";
	}
	public Auto(@Value("1") int id,@Value("gastype") String name,@Autowired Meter meter) {
		super();
		this.id = id;
		this.name = name;
		this.meter = meter;
	}
	
}
