package com.jdbc.dao;
import java.util.List;

import com.jdbc.model.UserModel;


public interface UserDao {
	int add(UserModel user);
	UserModel getUser(int id);
	List<UserModel> getAllUsers();
	void updateUser(UserModel user);
	void deleteUser(int id);
	UserModel getUserByEmail(String email);

	
	

}
