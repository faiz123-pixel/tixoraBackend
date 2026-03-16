package com.learn.tixora.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.learn.tixora.entities.Movies;
import com.learn.tixora.entities.Shows;
import com.learn.tixora.entities.Theatres;

public interface ShowsRepository extends JpaRepository<Shows, Integer>{
	
	List<Shows> findByMovie(Movies movies);
	
	@Query("SELECT DISTINCT s.screen.theatre FROM Shows s WHERE s.movie.id = :movieId")
    List<Theatres> findTheatresByMovieId(Integer movieId);

}
