package com.learn.tixora.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.learn.tixora.entities.User;


public interface UserRepository extends JpaRepository<User, Integer>{

	boolean existsByMobileNo(String mobileNo);
	
	User findByMobileNo(String mobileNo);
	
}
