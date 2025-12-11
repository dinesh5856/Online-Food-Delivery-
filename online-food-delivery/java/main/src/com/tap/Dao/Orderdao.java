package com.tap.Dao;

import java.util.List;

import com.tap.Module.Order;


public interface Orderdao {
	Order getOrder(int orderId);
	 int addOrder(Order order);
	 void updateOrder(Order order);
	 void deleteOrder(int orderId);
	  List<Order> getAllOrder();
}
