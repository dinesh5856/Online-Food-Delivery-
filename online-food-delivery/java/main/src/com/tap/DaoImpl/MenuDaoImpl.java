package com.tap.DaoImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.tap.Dao.Memudao;
import com.tap.Module.Menu;
import com.tap.Module.Restaurant;
import com.tap.util.Dbconnection;

public class MenuDaoImpl implements Memudao {

	private static final String insert = "insert into menu (menu_id,menuname,price,isAvailable,description,rating,imageURl)"+"values(?,?,?,?,?,?,?)";
	private static final String getMenu = "select* from menu where menu_id=?";
	private static final String updatemenu = "update menu set menuname=?,price=?,isAvailable=?,description=?,rating=?,imageURl=?" ;
	private static final String deletemenu = "delete from menu where menu_id=?";
	private static final String getAllMenu = "select* from menu";
	private static final String getMenubyrestaurant = "select* from menu where resturant_id=?";

	@Override
	public Menu getMemu(int menuid) {
		Menu restu=null;
		 try(Connection con=Dbconnection.getConnection(); PreparedStatement ptmst= con.prepareStatement(getMenu);){
			 ptmst.setInt(1, menuid);
			  ResultSet res=ptmst.executeQuery();
			  while(res.next())
			  {
				  int id=res.getInt("menu_id");
				  String name=res.getString("menuname");
				 int price=res.getInt("price");
				 String isAvailable=res.getString("isAvailable");
				 String description=res.getString("description");
				 int rating=res.getInt("rating");
				 String image=res.getString("imageURl");
				 int resturant_id=res.getInt("resturant_id");
				 
				 restu=new Menu(id,name,price,isAvailable,description,rating,image,resturant_id);
				  }
		 } catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return restu;
		
	}

	@Override
	public void addMemu(Menu menu) {
		
		try(Connection con=Dbconnection.getConnection(); PreparedStatement ptmst=con.prepareStatement(insert);) {
			ptmst.setInt(1, menu.getMenuid());
			ptmst.setString(2, menu.getMenuname());
			ptmst.setInt(3, menu.getPrice());
			ptmst.setString(4, menu.getIsAvailable());
			ptmst.setString(5, menu.getDecrption());
			ptmst.setInt(6,menu.getRating() );
			ptmst.setString(7, menu.getImageURl() );
			
			 
				  int res=ptmst.executeUpdate();
					 System.out.println(res);
					 
				
			 
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public void updateMemu(Menu menu) {
		try(Connection con=Dbconnection.getConnection(); PreparedStatement ptmst= con.prepareStatement(updatemenu);) {
			 
			 ptmst.setString(1,menu.getMenuname() );
			 ptmst.setInt(2,menu.getPrice() );
			 ptmst.setString(3,menu.getIsAvailable() );
			 ptmst.setString(4,menu.getDecrption() );
			 ptmst.setInt(5,menu.getRating() );
			 ptmst.setString(6,menu.getImageURl() );
			 
			 
			 
			 int res=ptmst.executeUpdate();
			 System.out.println(res);
				
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	@Override
	public void deleteMemu(int menuid) {
		 try(Connection con=Dbconnection.getConnection(); PreparedStatement ptmst= con.prepareStatement(deletemenu);) {
			 ptmst.setInt(1, menuid);
			 int res=ptmst.executeUpdate();
			 System.out.println(res);
		 } catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	@Override
	public List<Menu> getAllMemu() {
		// TODO Auto-generated method stub
		ArrayList<Menu> menulist=new ArrayList();
		try(Connection con=Dbconnection.getConnection(); PreparedStatement ptmst= con.prepareStatement(getAllMenu);){
			
			  ResultSet res=ptmst.executeQuery();
			  while(res.next())
			  {
				  int id=res.getInt("menu_id");
				  String name=res.getString("menuname");
				 int price=res.getInt("price");
				 String isAvailable=res.getString("isAvailable");
				 String description=res.getString("description");
				 int rating=res.getInt("rating");
				 String image=res.getString("imageURl");
				 int restaurantid=res.getInt("resturant_id");
				 Menu menu=new Menu(id,name,price,isAvailable,description,rating,image,restaurantid);
				 menulist.add(menu);
				 
				  }
		 } catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return menulist;
	}

	@Override
	public List<Menu> getMemubyrestaurant(int resturantid) {
		ArrayList<Menu> menulist=new ArrayList();
		 try(Connection con=Dbconnection.getConnection(); PreparedStatement ptmst= con.prepareStatement(getMenubyrestaurant);){
			 ptmst.setInt(1, resturantid);
			  ResultSet res=ptmst.executeQuery();
			  while(res.next())
			  {
				  int id=res.getInt("menu_id");
				  String name=res.getString("menuname");
				 int price=res.getInt("price");
				 String isAvailable=res.getString("isAvailable");
				 String description=res.getString("description");
				 int rating=res.getInt("rating");
				 String image=res.getString("imageURl");
				 int resturant_id=res.getInt("resturant_id");
				 Menu menu=new Menu(id,name,price,isAvailable,description,rating,image,resturant_id);
				 menulist.add(menu);
				  }
		 } catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return menulist;
	}

}
