package com.tap.Dao;

import java.util.List;

import com.tap.Module.Orderitems;

public interface Orderitemsdao{
	Orderitems getOrderitems(int orderitemsid);
	 void addOrderitems(Orderitems orderitems);
	 void updateOrderitems(Orderitems orderitems);
	 void deleteOrderitems(int orderitemsid);
	  List<Orderitems> getAllOrderitems();
}
