package com.learn.tixora.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.learn.tixora.entities.Movies;

public interface MoviesRepository extends JpaRepository<Movies, Integer>{
	
	List<Movies> findByGenre(String genre);

}
