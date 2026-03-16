package com.learn.tixora.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.learn.tixora.entities.BookingSeats;
import com.learn.tixora.entities.Shows;

public interface BookingSeatsRepository extends JpaRepository<BookingSeats, Integer> {

	List<BookingSeats> findByShow(Shows show);
	
	
	
	
}
