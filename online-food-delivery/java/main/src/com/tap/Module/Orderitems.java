package com.tap.Module;

public class Orderitems {
	private int orderitemsid;
	private int orderid;
	private String itemsName;
	private int menuid;
	private int totalPrice;
	private int qty;
	
	
	
	
	public Orderitems(int orderitemsid, int orderid, String itemsName, int menuid, int totalPrice, int qty) {
		super();
		this.orderitemsid = orderitemsid;
		this.orderid = orderid;
		this.itemsName = itemsName;
		this.menuid = menuid;
		this.totalPrice = totalPrice;
		this.qty = qty;
	}


	public Orderitems(int orderid, int menuid, int totalPrice, int qty) {
		super();
		this.orderid = orderid;
		this.menuid = menuid;
		this.totalPrice = totalPrice;
		this.qty = qty;
	}


	public int getOrderitemsid() {
		return orderitemsid;
	}
	
	public void setOrderitemsid(int orderitemsid) {
		this.orderitemsid = orderitemsid;
	}
	public int getOrderid() {
		return orderid;
	}
	public void setOrderid(int orderid) {
		this.orderid = orderid;
	}
	public String getItemsName() {
		return itemsName;
	}
	public void setItemsName(String itemsName) {
		this.itemsName = itemsName;
	}
	public int getMenuid() {
		return menuid;
	}
	public void setMenuid(int menuid) {
		this.menuid = menuid;
	}
	public int getTotalPrice() {
		return totalPrice;
	}
	public void setTotalPrice(int totalPrice) {
		this.totalPrice = totalPrice;
	}
	public int getQty() {
		return qty;
	}


	public void setQty(int qty) {
		this.qty = qty;
	}


	@Override
	public String toString() {
		return "Orderitems [orderitemsid=" + orderitemsid + ", orderid=" + orderid + ", itemsName=" + itemsName
				+ ", menuid=" + menuid + ", totalPrice=" + totalPrice + ", qty=" + qty + "]";
	}
	
	

}
