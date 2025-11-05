package com.app.external.service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.app.model.RequestCheck;
import com.app.model.User;

@FeignClient(name = "USER-SERVICE" , url = "http://localhost:8051")
public interface UserService {
	
	@PostMapping("/user/findBy-pan-addhar")
	User getByPanAndAddhar(@RequestBody RequestCheck request);
	
	@GetMapping("/user/byId/{userId}")
    User findUserByUserId(@PathVariable Integer userId);

}
