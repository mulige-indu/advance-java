package org.jsp;

import javax.persistence.EmbeddedId;
import javax.persistence.Entity;

@Entity
public class Author {
	private String aname;
	@EmbeddedId
	private Book  book;
	public String getAname() {
		return aname;
	}
	public void setAname(String aname) {
		this.aname = aname;
	}
	public Book getBook() {
		return book;
	}
	public void setBook(Book book) {
		this.book = book;
	}
	
}
