package com.tap.DaoImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.tap.Dao.Restaurantdao;
import com.tap.Module.Restaurant;
import com.tap.util.Dbconnection;

public class RestuarantDaoImpl implements Restaurantdao{

	private static final String addrestaurant = "insert into restaurant (resturant_id,RestaurantName,Address,Rating,ciliine,deliveryTime,isActive,ImageURL,description)"+"values(?,?,?,?,?,?,?,?,?)";
	private static final String updaterestaurant = "update restaurant set RestaurantName=?,Address=?,Rating=?,ciliine=?,deliveryTime=?,isActive=?,ImageURL=?,description=? where resturant_id=? ";
	private static final String getrestaurant = "select*from restaurant where resturant_id=?";
	private static final String deleterestaurant = "delete from restaurant where resturant_id=?";
	private static final String fetch = "select* from restaurant";

	@Override
	public Restaurant getRestaurant(int restaurantId) {
		Restaurant restu=null;
		 try(Connection con=Dbconnection.getConnection(); PreparedStatement ptmst= con.prepareStatement(getrestaurant);){
			 ptmst.setInt(1, restaurantId);
			  ResultSet res=ptmst.executeQuery();
			  while(res.next())
			  {
				  int id=res.getInt("resturant_id");
				  String name=res.getString("RestaurantName");
				  String address=res.getString("Address");
				  String rating=res.getString("Rating");
				  String ciliine=res.getString("ciliine");
				  String delivery=res.getString("deliveryTime");
				  String active=res.getString("isActive");
				  String image=res.getString("ImageURL");
				  String description=res.getString("description");
				  restu=new Restaurant(id,name,address,rating,ciliine,delivery,active,image,description);
				  }
		 } catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return restu;
	}

	
	

	@Override
	public void addRestaurant(Restaurant restaurant) {
		 try(Connection con=Dbconnection.getConnection(); PreparedStatement ptmst= con.prepareStatement(addrestaurant);) {
			 ptmst.setInt(1,restaurant.getRestaurantid() );
			 ptmst.setString(2,restaurant.getRestaurantname() );
			 ptmst.setString(3,restaurant.getRestaurantaddress() );
			 ptmst.setString(4,restaurant.getRestaurantname() );
			 ptmst.setString(5,restaurant.getCiliine() );
			 ptmst.setString(6,restaurant.getRestaurantdeliverytime() );
			 ptmst.setString(7,restaurant.getIsActive() );
			 ptmst.setString(8,restaurant.getRestaurantImageURL() );
			 ptmst.setString(9,restaurant.getDescription() );


			 int res=ptmst.executeUpdate();
			 System.out.println(res);
			 
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	@Override
	public void updateRestaurant(Restaurant restaurant) {
	
		 try(Connection con=Dbconnection.getConnection(); PreparedStatement ptmst= con.prepareStatement(updaterestaurant);) {
			 
			 ptmst.setString(1,restaurant.getRestaurantname() );
			 ptmst.setString(2,restaurant.getRestaurantaddress() );
			 ptmst.setString(3,restaurant.getRestaurantname() );
			 ptmst.setString(4,restaurant.getCiliine() );
			 ptmst.setString(5,restaurant.getRestaurantdeliverytime() );
			 ptmst.setString(6,restaurant.getIsActive() );
			 ptmst.setString(7,restaurant.getRestaurantImageURL() ); 
			 ptmst.setString(8, restaurant.getDescription());
			 ptmst.setInt(9, restaurant.getRestaurantid());
			 
			 int res=ptmst.executeUpdate();
			 System.out.println(res);
		
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	}

	@Override
	public void deleteRestaurant(int restaurantid) {
		// TODO Auto-generated method stub
		 try(Connection con=Dbconnection.getConnection(); PreparedStatement ptmst= con.prepareStatement(deleterestaurant);) {
			 ptmst.setInt(1, restaurantid);
			 int res=ptmst.executeUpdate();
			 System.out.println(res);
		 } catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	@Override
	public List<Restaurant> getAllRestaurant(){
		ArrayList<Restaurant> restaurantlist=new ArrayList();
		try(Connection con=Dbconnection.getConnection(); PreparedStatement ptmst= con.prepareStatement(fetch);) {
			ResultSet res=ptmst.executeQuery();
			 while(res.next())
			  {
				  int id=res.getInt("resturant_id");
				  String name=res.getString("RestaurantName");
				  String address=res.getString("Address");
				  String rating=res.getString("Rating");
				  String ciliine=res.getString("ciliine");
				  String delivery=res.getString("deliveryTime");
				  String active=res.getString("isActive");
				  String image=res.getString("ImageURL");
				  String description=res.getString("description");
				  Restaurant restu=new Restaurant(id,name,address,rating,ciliine,delivery,active,image,description);
				  restaurantlist.add(restu);
				  }
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return restaurantlist;
	}

	
}
