package org.jsp.controller;

import java.util.ArrayList;
import java.util.List;

import org.jsp.dao.AuthorsBooksDao;
import org.jsp.dao.RestaurantsDishesDao;
import org.jsp.dto.Authors;
import org.jsp.dto.Books;
import org.jsp.dto.Dishes;
import org.jsp.dto.Restaurants;

public class RestaurantsDishesController {
	public static void main(String[] args) {
		RestaurantsDishesDao dao=new RestaurantsDishesDao();
		
		Dishes dishe1=new Dishes();
		dishe1.setBname("idily");
		Dishes dishe2=new Dishes();
		dishe2.setBname("vada");
		
		List<Dishes> dishes=new ArrayList<Dishes>();
		dishes.add(dishe1);
		dishes.add(dishe2);
		
		Restaurants restaurant1=new Restaurants();
		restaurant1.setName("paradise");
		restaurant1.setDishes(dishes);
		Restaurants restaurant2=new Restaurants();
		restaurant2.setName("dilsknagar");
		restaurant2.setDishes(dishes);
		
		dao.saveRestaurants(restaurant1);
		dao.saveRestaurants(restaurant2);
	}
}
