package org.jsp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Camera {
	private int id;
	private String name;
	private Lens lens;
	@Override
	public String toString() {
		return "Camera [id=" + id + ", name=" + name + ", lens=" + lens + "]";
	}
	public Camera(@Value("1")int id,@Value("indu") String name,@Autowired Lens lens) {
		super();
		this.id = id;
		this.name = name;
		this.lens = lens;
	}
	
}
