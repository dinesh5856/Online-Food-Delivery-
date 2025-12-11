package com.tap.DaoImpl;

import com.tap.Dao.UserDao;
import com.tap.Module.User;
import com.tap.util.*;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.tap.util.Dbconnection;

public class UserDaoImpl implements UserDao {

	private static final String Inter_user = "insert into user (user_name,user_email,user_number,user_password,user_address,role,LoginDate,LasteLogin)"+"values(?,?,?,?,?,?,?,?)";
	private static final String update = "update user set user_name=?,user_email=?,user_number=?,user_password=?,user_address=? where user_id=?";
	private static final String getUser = "select*from user where user_id=?";
	private static final String delect ="delete from user where user_id=?" ;
	private static final String fetch = "select * from user";

	@Override
	public User getUser(int userId)  {
		User user=null;
		 
		try (Connection con=Dbconnection.getConnection(); PreparedStatement ptmst= con.prepareStatement(getUser);){
			ptmst.setInt(1, userId);
			 ResultSet res=ptmst.executeQuery();
			 while(res.next())
			 {
				 int id=res.getInt("user_id");
				 String name=res.getString("user_name");
				 String email=res.getString("user_email");
				 String number=res.getString("user_number");
				 String pass=res.getString("user_password");
				 String address=res.getString("user_address");
				 String role=res.getString("role");
				user = new User(id,name,email,number,pass,address,role);
			 }
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
		return user;
	}

	@Override
	public int addUser(User user) {
		int res=0;
		try (Connection connection=Dbconnection.getConnection();PreparedStatement ptmst=connection.prepareStatement(Inter_user);){
		
			ptmst.setString(1, user.getUsername());
			ptmst.setString(2,user.getUseremail());
			ptmst.setString(3, user.getNumber());
			ptmst.setString(4, user.getPassword());
			ptmst.setString(5, user.getAddress());
			ptmst.setString(6, user.getRole());
			ptmst.setTimestamp(7,new Timestamp(System.currentTimeMillis()));
			ptmst.setTimestamp(8, new Timestamp(System.currentTimeMillis()));
			  res=ptmst.executeUpdate();
			
		
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
		return res;
		
	}

	@Override
	public void updateUser(User user) {
		 
		try (Connection con=Dbconnection.getConnection(); PreparedStatement ptmst= con.prepareStatement(update);){
			ptmst.setString(1, user.getUsername());
			ptmst.setString(2,user.getUseremail());
			ptmst.setString(3, user.getNumber());
			ptmst.setString(4, user.getPassword());
			ptmst.setString(5, user.getAddress());
			ptmst.setInt(6, user.getUserid());
			int res=ptmst.executeUpdate();
			System.out.print(res);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public void deleteUser(int user) {
		try (Connection con=Dbconnection.getConnection(); PreparedStatement ptmst= con.prepareStatement(delect);){
			ptmst.setInt(1, user);
			 int res=ptmst.executeUpdate();
			 System.out.println(res);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}// TODO Auto-generated method stub
		
	

	@Override
	public List<User> getAllUser() {
		ArrayList<User>userlist=new ArrayList();
		try (Connection con=Dbconnection.getConnection(); PreparedStatement ptmst= con.prepareStatement(fetch);){
			ResultSet res=ptmst.executeQuery();
			while(res.next())
			 {
				 int id=res.getInt("user_id");
				 String name=res.getString("user_name");
				 String email=res.getString("user_email");
				 String number=res.getString("user_number");
				 String pass=res.getString("user_password");
				 String address=res.getString("user_address");
				 String role=res.getString("role");
				User user = new User(id,name,email,number,pass,address,role);
				userlist.add(user);
			 }
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return userlist;
	}

	public boolean verifyUser(String email, String password) {
		// TODO Auto-generated method stub
		  try {
		        Connection conn = Dbconnection.getConnection();
		        String sql = "SELECT * FROM user WHERE user_email=? AND user_password=?";
		        PreparedStatement pst = conn.prepareStatement(sql);
		        pst.setString(1, email);
		        pst.setString(2, password);

		        ResultSet rs = pst.executeQuery();
		        return rs.next();

		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		return false;
	}

	public User getUserByEmail(String email) {
	    User user = null;
	    String sql = "SELECT user_id, user_name, user_email, user_number, user_address, role FROM user WHERE user_email = ?";

	    try (Connection con = Dbconnection.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {

	        ps.setString(1, email);

	        try (ResultSet rs = ps.executeQuery()) {
	            if (rs.next()) {
	                user = new User();
	                user.setUserid(rs.getInt("user_id"));
	                user.setUsername(rs.getString("user_name"));
	                user.setUseremail(rs.getString("user_email"));
	                user.setNumber(rs.getString("user_number"));
	                user.setAddress(rs.getString("user_address"));
	                user.setRole(rs.getString("role"));
	            }
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return user;
	}

}
