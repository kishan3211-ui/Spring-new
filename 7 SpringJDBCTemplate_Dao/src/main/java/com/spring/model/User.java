package com.spring.model;


public class User{
	
	int id;
	String name, email;
	
	public User() {}

	public User(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}

	public User(String name, String email) {
		super();
		this.name = name;
		this.email = email;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "User [uid" +id+"name "+name+"email"+email+"]";
	}

	
	
	
	
}