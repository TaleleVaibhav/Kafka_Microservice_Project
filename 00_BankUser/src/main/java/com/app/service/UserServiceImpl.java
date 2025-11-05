package com.app.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.app.exception.UserNotFoundException;
import com.app.model.User;
import com.app.model.UserRole;
import com.app.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService{
	
	@Autowired
	private UserRepository userRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;
	
	
	@Override
	public User createUser(User user) {
		
		 String encryptedPassword = passwordEncoder.encode(user.getPassword());
		 user.setPassword(encryptedPassword);
	
		return userRepository.save(user);
	}

	@Override
	public List<User> showUsers() {
		return userRepository.findAll();
	}

	@Override
	public User findByUserId(Integer userId) {
		
		 User user = userRepository.findById(userId)
		            .orElseThrow(() -> new UserNotFoundException("User With User-Id " + userId + " is not found"));
		  
		    
		    return user;
	}
	

	@Override
	public User updateUser(User user, Integer userId) {
		User existingUser = findByUserId(userId);
		
		if(existingUser != null) {
			existingUser.setName(user.getName());
			existingUser.setEmail(user.getEmail());
			existingUser.setMobileNo(user.getMobileNo());
			existingUser.setPassword(passwordEncoder.encode(user.getPassword()));
			existingUser.setAddharNumber(user.getAddharNumber());
			existingUser.setPancardNumber(user.getPancardNumber());
			if(existingUser.getRoles()== UserRole.ADMIN) {
				existingUser.setRoles(UserRole.ADMIN);
			}
			
		}
		
		return userRepository.save(existingUser);
	}

	@Override
	public void deleteUser(Integer userId) {
		
		if(findByUserId(userId) != null){
			userRepository.deleteById(userId);
		}
		
	}

	@Override
	public User findByPanAndAdhar(String pancardNumber, String addharNumber) {
		
		return userRepository.findByPancardNumberAndAddharNumber(pancardNumber, addharNumber);
	}
	
	@Override
	 public String findEmailByName(String name)
	    {
	        User user = userRepository.findByName(name);
//	        if (user.isPresent()) {
//	        	System.out.println("User Retrieved: " + user.orElse(null));
//	            return user.get().getEmail();
//	        }
	        return user.getEmail();
	    }



}
