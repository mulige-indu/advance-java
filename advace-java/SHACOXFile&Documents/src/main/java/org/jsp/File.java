package org.jsp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class File {
	@Value("1")
	private int id;
	@Value("indu")
	private String name;
	@Value("20")
	private int pages;
	@Autowired
	private Documents documents;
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
	public int getPages() {
		return pages;
	}
	public void setPages(int pages) {
		this.pages = pages;
	}
	public Documents getDocuments() {
		return documents;
	}
	public void setDocuments(Documents documents) {
		this.documents = documents;
	}
	@Override
	public String toString() {
		return "File [id=" + id + ", name=" + name + ", pages=" + pages + ", documents=" + documents + "]";
	}
	
}
