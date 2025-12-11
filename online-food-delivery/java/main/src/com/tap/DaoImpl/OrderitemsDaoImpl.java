package com.tap.DaoImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.tap.Dao.Orderitemsdao;
import com.tap.Module.Menu;
import com.tap.Module.Orderitems;
import com.tap.util.Dbconnection;

public  class OrderitemsDaoImpl implements Orderitemsdao{

	private static final String getorderitems = "select * from orderitems where OrderItems_id=?";
	private static final String insert = "insert into orderitems (OrderItems_id,Order_id,ItemsName,menu_id,totalPrice,qty)"+"values(?,?,?,?,?,?)";
	private static final String updateorderitems = "update orderitems set ItemsName=?,totalPrice=? where OrderItems_id=? ";
	private static final String deleteorderitems = "delete from orderitems where OrderItems_id=?";
	private static final String getALLOrderitems="select*from orderitems";

	@Override
	public Orderitems getOrderitems(int orderitemsid) {
		Orderitems orderitems=null;
		try(Connection con=Dbconnection.getConnection(); PreparedStatement ptmst= con.prepareStatement(getorderitems);){
			 ptmst.setInt(1, orderitemsid);
			  ResultSet res=ptmst.executeQuery();
			  while(res.next())
			  {
				  int id=res.getInt("OrderItems_id");
				  int  Orderid=res.getInt("Order_id");
				
				 String ItemsName=res.getString("ItemsName");
				 int menuid=res.getInt("menu_id");
				 int totalPrice=res.getInt("totalPrice");
				int qty=res.getInt("qty");
				 
				 orderitems=new Orderitems(id,Orderid,ItemsName,menuid,totalPrice,qty);
				  }
		 } catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return orderitems;
	}

	@Override
	public void addOrderitems(Orderitems orderitems) {
		try(Connection con=Dbconnection.getConnection(); PreparedStatement ptmst=con.prepareStatement(insert);) {
			ptmst.setInt(1, orderitems.getOrderitemsid());
			ptmst.setInt(2, orderitems.getOrderid());
			ptmst.setString(3, orderitems.getItemsName());
			ptmst.setInt(4, orderitems.getMenuid());
			ptmst.setInt(5, orderitems.getTotalPrice());
		    ptmst.setInt(6, orderitems.getQty());
			
			 
				  int res=ptmst.executeUpdate();
					 System.out.println(res);
					 
				
			 
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	@Override
	public void updateOrderitems(Orderitems orderitems) {
		try(Connection con=Dbconnection.getConnection(); PreparedStatement ptmst= con.prepareStatement(updateorderitems);) {
			 
			 ptmst.setString(1,orderitems.getItemsName() );
			 ptmst.setInt(2,orderitems.getTotalPrice() );
			 ptmst.setInt(3,orderitems.getOrderitemsid() );
			 int res=ptmst.executeUpdate();
			 System.out.println(res);
				
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	@Override
	public void deleteOrderitems(int orderitemsid) {

		try(Connection con=Dbconnection.getConnection(); PreparedStatement ptmst= con.prepareStatement(deleteorderitems);) {
			 ptmst.setInt(1, orderitemsid);
			 int res=ptmst.executeUpdate();
			 System.out.println(res);
		 } catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	@Override
	public List<Orderitems> getAllOrderitems() {
		// TODO Auto-generated method stub
		ArrayList<Orderitems> orderitemslist=new ArrayList();
		try(Connection con=Dbconnection.getConnection(); PreparedStatement ptmst= con.prepareStatement(getALLOrderitems);){
			  ResultSet res=ptmst.executeQuery();
			  while(res.next())
			  {
				  int id=res.getInt("OrderItems_id");
				  int  Orderid=res.getInt("Order_id");
				
				 String ItemsName=res.getString("ItemsName");
				 int menuid=res.getInt("menu_id");
				 int totalPrice=res.getInt("totalPrice");
				int qty=res.getInt("qty");
				 
				 Orderitems orderitems=new Orderitems(id,Orderid,ItemsName,menuid,totalPrice,qty);
				 orderitemslist.add(orderitems);
				  }
		 } catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return orderitemslist;
	}

	

}
