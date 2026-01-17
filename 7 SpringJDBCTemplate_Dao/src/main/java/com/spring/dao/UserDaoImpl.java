package com.spring.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import javax.swing.tree.RowMapper;
import javax.swing.tree.TreePath;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.spring.model.User;


@Repository

public class UserDaoImpl implements UserDao{
	
	@Autowired
	
	JdbcTemplate jdbcTemplate;
	
	RowMapper rowMapper = new RowMapper() {
		
		public User rowMapper(ResultSet rs, int rowNo) throws SQLException{
			
			User user = new User();
			user.setId(rs.getInt("id"));
			user.setName(rs.getString("name"));
			user.setEmail(rs.getString("email"));
			
			return user;
		}

		@Override
		public int[] getRowsForPaths(TreePath[] path) {
			// TODO Auto-generated method stub
			return null;
		}
		
		
		
	};

	@Override
	public void addUser(User user) {
		String query = "insert into student (name,email) values (?,?)";
		jdbcTemplate.update(query, user.getName(), user.getEmail());
		// TODO Auto-generated method stub
		
	}

	@Override
	public void deleteUser(User userId) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void updateUser(User user) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void getById(User userId) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<User> getAllUser() {
		// TODO Auto-generated method stub
		return null;
	}
	
	
	
	
}