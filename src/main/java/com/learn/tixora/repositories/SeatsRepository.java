package com.learn.tixora.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.learn.tixora.entities.Seats;

public interface SeatsRepository extends JpaRepository<Seats, Integer>{

	
	@Modifying
	@Query("DELETE FROM Seats s WHERE s.screen.id = :screenId")
	void deleteByScreenId(Integer screenId);
	
	 List<Seats> findByScreenId(Integer screenId);
	 
	 List<Seats> findByIdIn(List<Integer> seatIds);
}
