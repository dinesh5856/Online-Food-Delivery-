package com.tap.DaoImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.tap.Dao.Orderdao;
import com.tap.Module.Order;
import com.tap.Module.Restaurant;
import com.tap.util.Dbconnection;

public class OrderDaoImpl implements Orderdao{

	private static final String addorder = "insert into orders (Order_date,restaurunt_id,user_id,totalamount,paymentMethod,status,address)"+"values(?,?,?,?,?,?,?)";
	private static final String getOrder = "select * from orders where orders_id=?";
	private static final String updateOrder = "update orders set restaurunt_id=?,user_id=?,totalamount=?,paymentMethod=?,status=?  address=? where user_id=?";
	private static final String delect = "delete from restaurant where user_id=?";
	private static final String getAllOrder = "select * from orders";

	@Override
	public Order getOrder(int orderId) {
		Order order=null;
		 try(Connection con=Dbconnection.getConnection(); PreparedStatement ptmst= con.prepareStatement(getOrder);){
			 ptmst.setInt(1, orderId);
			  ResultSet res=ptmst.executeQuery();
			  while(res.next())
			  {
				  int id=res.getInt("orders_id");
				  Timestamp  date=res.getTimestamp ("Order_date");
				  int restaurunt_id=res.getInt("restaurunt_id");
				  int user_id=res.getInt("user_id");
				  int totalamount=res.getInt("totalamount");
				  String paymentMethod=res.getString("paymentMethod");
				  String status=res.getString("status");
				  String address=res.getString("address");
				 order=new Order(id,date,restaurunt_id,user_id,totalamount,paymentMethod,status,address);
				
				  }
		 } catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return order;
	}

	@Override
	public int addOrder(Order order) {
		int orderId=0;
		 try(Connection con=Dbconnection.getConnection(); PreparedStatement ptmst= con.prepareStatement(addorder,Statement.RETURN_GENERATED_KEYS); ){
			
			 ptmst.setTimestamp(1,new Timestamp(System.currentTimeMillis()));
			 ptmst.setInt(2,order.getRestaruntid() );
			 ptmst.setInt(3,order.getUserid() );
			 ptmst.setInt(4,order.getTotalAmount() );
			 ptmst.setString(5,order.getPaymentMethod() );
			 ptmst.setString(6,order.getStatus());
			 ptmst.setString(7,order.getAddress() );
			
			 int res=ptmst.executeUpdate();
			 System.out.println(res);
			ResultSet keys= ptmst.getGeneratedKeys();
			while(keys.next()) {
				orderId=keys.getInt(1);
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		return orderId;
	}

	@Override
	public void updateOrder(Order order) {
		// TODO Auto-generated method stub
		try(Connection con=Dbconnection.getConnection(); PreparedStatement ptmst= con.prepareStatement(updateOrder); ){
			 
			
			 ptmst.setInt(1,order.getRestaruntid() );
			 ptmst.setInt(2,order.getUserid() );
			 ptmst.setInt(3,order.getTotalAmount() );
			 ptmst.setString(4,order.getPaymentMethod() );
			 ptmst.setString(5,order.getStatus());
			 ptmst.setString(6,order.getAddress() );
			
			 int res=ptmst.executeUpdate();
			 System.out.println(res);
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	@Override
	public void deleteOrder(int orderId) {
		// TODO Auto-generated method stub
		try (Connection con=Dbconnection.getConnection(); PreparedStatement ptmst= con.prepareStatement(delect);){
			ptmst.setInt(1, orderId);
			 int res=ptmst.executeUpdate();
			 System.out.println(res);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	@Override
	public List<Order> getAllOrder() {
		// TODO Auto-generated method stub
		ArrayList<Order> orderlist=new ArrayList();
		try(Connection con=Dbconnection.getConnection(); PreparedStatement ptmst= con.prepareStatement(getAllOrder);){
			  ResultSet res=ptmst.executeQuery();
			  while(res.next())
			  {
				  int id=res.getInt("orders_id");
				  Timestamp  date=res.getTimestamp ("Order_date");
				  int restaurunt_id=res.getInt("restaurunt_id");
				  int user_id=res.getInt("user_id");
				  int totalamount=res.getInt("totalamount");
				  String paymentMethod=res.getString("paymentMethod");
				  String status=res.getString("status");
				  String address=res.getString("address");
				  Order order=new Order(id,date,restaurunt_id,user_id,totalamount,paymentMethod,status,address);
				  orderlist.add(order);
				
				  }
		 } catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return orderlist;
	}

}
