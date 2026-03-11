package com.learn.tixora.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.learn.tixora.entities.BookingSeats;

public interface BookingSeatsRepository extends JpaRepository<BookingSeats, Integer> {

}
