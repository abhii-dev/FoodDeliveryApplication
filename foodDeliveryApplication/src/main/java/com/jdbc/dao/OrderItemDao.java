package com.jdbc.dao;

import java.util.List;

import com.jdbc.model.OrderItemModel;

public interface OrderItemDao {
	void add(OrderItemModel item);

    List<OrderItemModel> getItemsByOrder(int orderId);

    void delete(int id);
}
