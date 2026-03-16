package com.learn.tixora.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.learn.tixora.entities.Bookings;
import com.learn.tixora.entities.User;

public interface BookingsRepository extends JpaRepository<Bookings, Integer> {

	 List<Bookings> findByUser(User user);
	 
}
