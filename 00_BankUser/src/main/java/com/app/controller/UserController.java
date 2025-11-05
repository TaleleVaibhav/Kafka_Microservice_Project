package com.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.model.RequestCheck;
import com.app.model.User;
import com.app.service.UserService;

@RequestMapping("/user")
@RestController
public class UserController {
	
	@Autowired
	private UserService userService;
	
	@PostMapping("/register-user")
	public User registerUser(@RequestBody User user) {
		return userService.createUser(user);
	}
	
	@GetMapping("/show-users")
	public List<User> showAllUsers(){
		return userService.showUsers();
	}
	
	@GetMapping("/byId/{userId}")
	public User findUserByUserId(@PathVariable Integer userId) {
		return userService.findByUserId(userId);
	}
	
	@PostMapping("/update-user-details/{userId}")
	public User updateUserDetails(@RequestBody User user, @PathVariable Integer userId) {
		return userService.updateUser(user, userId);
	}

	@DeleteMapping("/delete-user/{userId}")
	public void deleteUser(@PathVariable Integer userId) {
	     userService.deleteUser(userId);
	}
	
	@PostMapping("/findBy-pan-addhar")
	public User getByPanAndAddhar(@RequestBody RequestCheck request) {
		
		String pancardNumber = request.getPancardNumber();
		String addharNumber = request.getAddharNumber();
		
		return userService.findByPanAndAdhar(pancardNumber, addharNumber);
		
	}
	
	@PostMapping("/find-email-by-name")
	public ResponseEntity<String> getEmailByUserName(@RequestBody String name) {
		String email = userService.findEmailByName(name);
	    if ("User Not Found".equals(email)) {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(email);
	    } else {
	        return ResponseEntity.ok(email);
	    }
	}
}
