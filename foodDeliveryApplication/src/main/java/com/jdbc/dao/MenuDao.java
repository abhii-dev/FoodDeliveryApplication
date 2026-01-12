package com.jdbc.dao;

import java.util.List;

import com.jdbc.model.MenuModel;


public interface MenuDao {
	void add(MenuModel menu);
	MenuModel getMenu(int id);
	List<MenuModel> getAllMenu();
	void updateMenu(MenuModel user);
	void deleteMenu(int id);
	List<MenuModel> getAllMenuRestaurantId(int restaurantId);

}
