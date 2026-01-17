package com.spring.dao;

import java.util.List;

import com.spring.model.User;

public interface UserDao{
	
	void addUser (User user);
	void deleteUser(User userId);
   void updateUser(User user);
   void getById(User userId);
	List<User> getAllUser();
	
	
}