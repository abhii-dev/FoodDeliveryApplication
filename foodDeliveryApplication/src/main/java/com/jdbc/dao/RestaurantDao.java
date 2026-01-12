package com.jdbc.dao;

import java.util.List;

import com.jdbc.model.RestaurantModel;

public interface RestaurantDao { 
	void add(RestaurantModel rest);
	RestaurantModel getRest(int id);
	List<RestaurantModel> getAllRest();
	void updateRest(RestaurantModel user);
	void deleteRest(int id);
	

}
