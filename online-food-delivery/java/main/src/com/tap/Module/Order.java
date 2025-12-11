package com.tap.Module;

import java.sql.Timestamp;

public class Order {
	private int orderid;
	private Timestamp date; 
	private int restaruntid;
	private int userid;
	private int totalAmount;
	private String paymentMethod;
	private String status;
	private String address;
	
	@Override
	public String toString() {
		return "Order [orderid=" + orderid + ", date=" + date + ", restaruntid=" + restaruntid + ", userid=" + userid
				+ ", totalAmount=" + totalAmount + ", paymentMethod=" + paymentMethod + ", status=" + status
				+ ", address=" + address + "]";
	}
	public Order(int restaruntid, int userid, int totalAmount, String paymentMethod, String status, String address) {
		super();
		this.restaruntid = restaruntid;
		this.userid = userid;
		this.totalAmount = totalAmount;
		this.paymentMethod = paymentMethod;
		this.status = status;
		this.address = address;
	}
	public Order(Timestamp date, int restaruntid, int userid, int totalAmount, String paymentMethod, String status,
			String address) {
		super();
		this.date = date;
		this.restaruntid = restaruntid;
		this.userid = userid;
		this.totalAmount = totalAmount;
		this.paymentMethod = paymentMethod;
		this.status = status;
		this.address = address;
	}
	public Order(int orderid, Timestamp date, int restaruntid, int userid, int totalAmount, String paymentMethod,
			String status, String address) {
		super();
		this.orderid = orderid;
		this.date = date;
		this.restaruntid = restaruntid;
		this.userid = userid;
		this.totalAmount = totalAmount;
		this.paymentMethod = paymentMethod;
		this.status = status;
		this.address = address;
	}
	public int getOrderid() {
		return orderid;
	}
	public void setOrderid(int orderid) {
		this.orderid = orderid;
	}
	public Timestamp getDate() {
		return date;
	}
	public void setDate(Timestamp date) {
		this.date = date;
	}
	public int getRestaruntid() {
		return restaruntid;
	}
	public void setRestaruntid(int restaruntid) {
		this.restaruntid = restaruntid;
	}
	public int getUserid() {
		return userid;
	}
	public void setUserid(int userid) {
		this.userid = userid;
	}
	public int getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(int totalAmount) {
		this.totalAmount = totalAmount;
	}
	public String getPaymentMethod() {
		return paymentMethod;
	}
	public void setPaymentMethod(String paymentMethod) {
		this.paymentMethod = paymentMethod;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	

}
