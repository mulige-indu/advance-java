package org.jsp.controller;

import java.util.ArrayList;
import java.util.List;

import org.jsp.dao.AuthorsBooksDao;
import org.jsp.dto.Authors;
import org.jsp.dto.Books;

public class AuthorsBooksController {
	public static void main(String[] args) {
		AuthorsBooksDao dao=new AuthorsBooksDao();
		
		Books book1=new Books();
		book1.setBname("science");
		Books book2=new Books();
		book2.setBname("maths");
		
		List<Books> books=new ArrayList<Books>();
		books.add(book2);
		books.add(book1);
		
		Authors author1=new Authors();
		author1.setName("indu");
		author1.setBooks(books);
		Authors author2=new Authors();
		author2.setName("sachin");
		author2.setBooks(books);
		
		dao.savevAuthors(author1);
		dao.savevAuthors(author2);
	}
}
