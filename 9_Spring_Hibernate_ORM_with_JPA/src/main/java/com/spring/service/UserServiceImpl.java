package com.spring.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.dao.UserDao;
import com.spring.model.User;

import jakarta.transaction.Transactional;

@Service
@Transactional

public class UserServiceImpl implements UserService{
	
	
	@Autowired
	public UserDao userDao;

	@Override
	public void add(User user) {
		// TODO Auto-generated method stub
		userDao.add(user);
		
		
	}

	@Override
	public void update(User user) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void delete(int id) throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void getById(int id) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<User> getAllUser() {
		// TODO Auto-generated method stub
		return null;
	}
	
}