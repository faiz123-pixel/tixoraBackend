package com.learn.tixora.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.learn.tixora.dtos.MoviesDto;
import com.learn.tixora.services.MovieService;

@RestController
@RequestMapping("/movies")
@CrossOrigin
public class MovieController {
	
	@Autowired
	private MovieService movieService;
	
	@PostMapping
	public ResponseEntity<MoviesDto> addMovie(@RequestBody MoviesDto moviesDto)
	{
		MoviesDto savedmovie = movieService.addMovie(moviesDto);
		return new ResponseEntity<MoviesDto>(savedmovie ,HttpStatus.CREATED);
		
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<MoviesDto> getMovieById(@PathVariable Integer id)
	{
		return ResponseEntity.ok(movieService.getMovieById(id));
	}
	
	@GetMapping("/genre/{id}")
	public ResponseEntity<List<MoviesDto>> getAllMoviesByGenre(@PathVariable Integer id)
	{
		return new ResponseEntity<List<MoviesDto>>(movieService.getAllMovieByGenre(id),HttpStatus.OK);
	}
	
	@GetMapping
	public ResponseEntity<List<MoviesDto>> getAllMovies()
	{
		return new ResponseEntity<List<MoviesDto>>(movieService.getAllMovie(),HttpStatus.OK);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Map<String,String>> deleteMovieById(@PathVariable Integer id)
	{
		movieService.deleteMovie(id);
		Map<String, String> response = new HashMap<String, String>();
		response.put("message", "Movie deleted successfully");
	    response.put("status", "success");
	    return ResponseEntity.ok(response);
	}
	
	@PutMapping("/{id}")
    public ResponseEntity<MoviesDto> updateScreen(
            @RequestBody MoviesDto moviesDto,
            @PathVariable Integer id) {

        return ResponseEntity.ok(movieService.updateMovie(moviesDto,id));
    }

}
