package com.spring.service;

import java.util.List;

import com.spring.model.User;

public interface UserService{
	
	public void add(User user);
	public void update(User user);
	public void delete(int id) throws Exception;
	public void getById(int id);
	
	public List<User> getAllUser();
	
}