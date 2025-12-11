package com.tap.Dao;

import java.util.List;

import com.tap.Module.Restaurant;

public interface Restaurantdao {
	Restaurant getRestaurant(int restaurantId);
	 void addRestaurant(Restaurant restaurant);
	 void updateRestaurant(Restaurant restaurant);
	 void deleteRestaurant(int restaurantid);
	  List<Restaurant> getAllRestaurant();


}
