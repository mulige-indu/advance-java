package org.jsp.Controller;

import java.util.ArrayList;
import java.util.List;

import org.jsp.dao.AuthorsBooksDao;
import org.jsp.dto.Authors;
import org.jsp.dto.Books;

public class AuthorBooksController {
	public static void main(String[] args) {
		AuthorsBooksDao dao=new AuthorsBooksDao();
		
		Authors author1=new Authors();
		author1.setName("indu");
		Authors author2=new Authors();
		author2.setName("sachin");
		
		List<Authors> authors=new ArrayList<Authors>();
		authors.add(author1);
		authors.add(author2);
		
		Books book1=new Books();
		book1.setName("maths");
		book1.setAuthors(authors);
		Books book2=new Books();
		book2.setName("science");
		book2.setAuthors(authors);
		
		List<Books> books=new ArrayList<Books>();
		books.add(book1);
		books.add(book2);
		
		author1.setBooks(books);
		author2.setBooks(books);
		
		dao.saveAuthors(author1);
		dao.saveAuthors(author2);
	}
}
