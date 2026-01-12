package com.jdbc.dao;

import java.util.List;

import com.jdbc.model.OrderModel;

	public interface OrderDao { 
		void add(OrderModel order);

	    OrderModel getOrder(int id);

	    List<OrderModel> getAllOrders();

	    void update(OrderModel order);

	    void delete(int id);;
		

	}

