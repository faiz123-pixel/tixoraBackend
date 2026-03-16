package com.learn.tixora.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.learn.tixora.entities.Screens;
import com.learn.tixora.entities.Theatres;

public interface ScreensRepository extends JpaRepository<Screens, Integer> {
	
	List<Screens> findByTheatre(Theatres theatres);

}
