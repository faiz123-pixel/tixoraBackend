package com.learn.tixora.services;

import java.util.List;

import com.learn.tixora.dtos.TheatresDto;

public interface TheatreService {
	
	TheatresDto addTheatre(TheatresDto theatresDto);
	
	TheatresDto updateTheatre(TheatresDto theatresDto,Integer id);
	
	TheatresDto getTheatreById(Integer id);
	
	List<TheatresDto> getAllTheatre();
	
	void deleteTheatre(Integer id);

}
