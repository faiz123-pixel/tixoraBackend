package com.learn.tixora.services;

import java.util.List;

import com.learn.tixora.dtos.MoviesDto;

public interface MovieService {
	
	MoviesDto addMovie(MoviesDto moviesDto);
	
	MoviesDto updateMovie(MoviesDto moviesDto,Integer id);
	
	MoviesDto getMovieById(Integer id);
	
	List<MoviesDto> getAllMovie();
	
	void deleteMovie(Integer id);

}
