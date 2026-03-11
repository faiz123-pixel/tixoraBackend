package com.learn.tixora.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.learn.tixora.entities.Bookings;

public interface BookingsRepository extends JpaRepository<Bookings, Integer> {

}
