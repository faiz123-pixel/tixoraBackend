package com.learn.tixora.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.learn.tixora.dtos.ShowsDto;
import com.learn.tixora.dtos.TheatresDto;
import com.learn.tixora.services.ShowsService;

@RestController
@RequestMapping("/shows")
@CrossOrigin
public class ShowsController {

    @Autowired
    private ShowsService showsService;

    @PostMapping
    public ResponseEntity<ShowsDto> addShow(@RequestBody ShowsDto showsDto) {

        ShowsDto savedShow = showsService.addShow(showsDto);
        return new ResponseEntity<>(savedShow, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ShowsDto> getShowById(@PathVariable Integer id) {

        return ResponseEntity.ok(showsService.getShowById(id));
    }

    @GetMapping
    public ResponseEntity<List<ShowsDto>> getAllShows() {

        return ResponseEntity.ok(showsService.getAllShows());
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteShow(@PathVariable Integer id) {

        showsService.deleteShow(id);

        Map<String, String> response = new HashMap<>();
        response.put("message", "Show deleted successfully");
        response.put("status", "success");

        return ResponseEntity.ok(response);
    }
    
    @PutMapping("/{id}")
	public ResponseEntity<ShowsDto> updateShow(@RequestBody ShowsDto showsDto, @PathVariable Integer id)
	{
    	ShowsDto updateShow = showsService.updateShow(showsDto, id);
		
		return ResponseEntity.ok(updateShow);
		
	}
    
    @GetMapping("/{movieId}/shows")
    public ResponseEntity<List<ShowsDto>> getShowsByMovie(@PathVariable Integer movieId) {
        return ResponseEntity.ok(showsService.getShowsByMovieId(movieId));
    }
    
    @GetMapping("/{movieId}/theatres")
    public ResponseEntity<List<TheatresDto>> getTheatresByMovie(@PathVariable Integer movieId) {
        return ResponseEntity.ok(showsService.getTheatresByMovieId(movieId));
    }
    
}