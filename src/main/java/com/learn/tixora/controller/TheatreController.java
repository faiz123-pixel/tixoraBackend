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

import com.learn.tixora.dtos.TheatresDto;
import com.learn.tixora.services.TheatreService;

@RestController
@RequestMapping("/theatres")
@CrossOrigin
public class TheatreController {

	@Autowired
	private TheatreService theatreService;
	
	@PostMapping
	public ResponseEntity<TheatresDto> addTheatre(@RequestBody TheatresDto theatresDto)
	{
		TheatresDto theatre = theatreService.addTheatre(theatresDto);
		return new ResponseEntity<TheatresDto>(theatre,HttpStatus.CREATED);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<TheatresDto> getTheatreById(@PathVariable Integer id)
	{
		return ResponseEntity.ok(theatreService.getTheatreById(id));
	}
	
	@GetMapping
	public ResponseEntity<List<TheatresDto>> getAllTheatres()
	{
		return new ResponseEntity<List<TheatresDto>>(theatreService.getAllTheatre(),HttpStatus.OK);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Map<String, String>> deleteTheatre(@PathVariable Integer id)
	{
		theatreService.deleteTheatre(id);
		Map<String, String> response = new HashMap<String, String>();
		response.put("message", "theatre deleted successfully");
	    response.put("status", "success");
	    return ResponseEntity.ok(response);
		
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<TheatresDto> updateWorkshop(@RequestBody TheatresDto theatresDto, @PathVariable Integer id)
	{
		TheatresDto updateTheatre = theatreService.updateTheatre(theatresDto, id);
		
		return ResponseEntity.ok(updateTheatre);
		
	}
	
	
}
