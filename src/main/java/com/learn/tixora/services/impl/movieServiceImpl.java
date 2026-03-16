package com.learn.tixora.services.impl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.learn.tixora.dtos.MoviesDto;
import com.learn.tixora.entities.Movies;
import com.learn.tixora.repositories.MoviesRepository;
import com.learn.tixora.services.MovieService;

@Service
public class movieServiceImpl implements MovieService{

	@Autowired
	private MoviesRepository moviesRepository;
	
	@Autowired
	private ModelMapper modelMapper;

	@Override
	public MoviesDto addMovie(MoviesDto moviesDto) {
		
		Movies movie = modelMapper.map(moviesDto, Movies.class);
		Movies savedMovies = moviesRepository.save(movie);
		return modelMapper.map(savedMovies, MoviesDto.class);
	}

	@Override
	public MoviesDto updateMovie(MoviesDto moviesDto, Integer id) {
		
		Movies movies = moviesRepository.findById(id).orElseThrow(()->new RuntimeException("Movie not found"));
		movies.setTitle(moviesDto.getTitle());
		movies.setDescription(moviesDto.getDescription());
		movies.setDuration(moviesDto.getDuration());
		movies.setLanguage(moviesDto.getLanguage());
		movies.setGenre(moviesDto.getGenre());
		movies.setReleaseDate(moviesDto.getReleaseDate());
		movies.setPosterUrl(moviesDto.getPosterUrl());
		Movies savedMovie = moviesRepository.save(movies);
		
		return modelMapper.map(savedMovie, MoviesDto.class);
	}

	@Override
	public MoviesDto getMovieById(Integer id) {
		
		Movies movies = moviesRepository.findById(id).orElseThrow(()->new RuntimeException("Id not found"));
		
		return modelMapper.map(movies, MoviesDto.class);
	}

	@Override
	public List<MoviesDto> getAllMovie() {
		
		List<Movies> allMovies = moviesRepository.findAll();
		
		return allMovies.stream().map(m->modelMapper.map(m, MoviesDto.class)).toList();
	}

	@Override
	public void deleteMovie(Integer id) {
		Movies movies= moviesRepository.findById(id).orElseThrow(()->new RuntimeException("Id not Found"));
		moviesRepository.delete(movies);
	}

	@Override
	public List<MoviesDto> getAllMovieByGenre(Integer id) {
		Movies movies = moviesRepository.findById(id).orElseThrow(()->new RuntimeException("Id not found"));
		
		List<Movies> byGenre = moviesRepository.findByGenre(movies.getGenre());
		
		return byGenre.stream().map(m->modelMapper.map(m, MoviesDto.class)).toList();
	}

}
