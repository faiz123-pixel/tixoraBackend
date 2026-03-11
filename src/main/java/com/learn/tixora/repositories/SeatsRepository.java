package com.learn.tixora.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.learn.tixora.entities.Seats;

public interface SeatsRepository extends JpaRepository<Seats, Integer>{

}
