package com.tap.Dao;


import java.util.List;

import com.tap.Module.User;


public interface UserDao {
	User getUser(int userId);
 int addUser(User user);
 void updateUser(User user);
 void deleteUser(int userId);
  List<User> getAllUser();
  User getUserByEmail(String email);

}
