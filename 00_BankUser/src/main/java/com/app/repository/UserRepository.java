package com.app.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.app.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, Integer>{
	
	//CustomMethod
	User findByPancardNumberAndAddharNumber(String pancardNumber, String addharNumber);

	//@Query("SELECT u FROM User u WHERE LOWER(u.name) = LOWER(:name)")
//	Optional<User> findByName(@Param("name") String name);
	
	User findByName(String name);

}
