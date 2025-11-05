package com.app.service;

import java.util.List;

import com.app.model.User;

public interface UserService {
	
	User createUser(User user);
	
	List<User> showUsers();
	
	User findByUserId(Integer userId);
	
	User updateUser(User user, Integer userId);
	
	void deleteUser(Integer userId);
	
	User findByPanAndAdhar(String email, String addharNumber);
	
	String findEmailByName(String name);
	

}
