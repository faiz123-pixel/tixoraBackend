package com.learn.tixora.services.impl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.learn.tixora.dtos.TheatresDto;
import com.learn.tixora.entities.Theatres;
import com.learn.tixora.repositories.TheatresRepository;
import com.learn.tixora.services.TheatreService;

@Service
public class TheatreServiceImpl implements TheatreService{
	
	@Autowired
	private TheatresRepository theatresRepository;
	
	@Autowired
	private ModelMapper modelMapper;

	@Override
	public TheatresDto addTheatre(TheatresDto theatresDto) {
		Theatres theatre = modelMapper.map(theatresDto, Theatres.class);
		Theatres saveTheatre = theatresRepository.save(theatre);
		return modelMapper.map(saveTheatre, TheatresDto.class);
	}

	@Override
	public TheatresDto updateTheatre(TheatresDto theatresDto, Integer id) {
		
		Theatres theatres = theatresRepository.findById(id).orElseThrow(()->new RuntimeException("Theatre not found"));
		theatres.setName(theatresDto.getName());
		theatres.setCityName(theatresDto.getCityName());
		theatres.setAddress(theatresDto.getAddress());
		Theatres savedTheatre = theatresRepository.save(theatres);
		
		return modelMapper.map(savedTheatre, TheatresDto.class);
	}

	@Override
	public TheatresDto getTheatreById(Integer id) {
		Theatres theatre = theatresRepository.findById(id).orElseThrow(()->new RuntimeException("Id no found"));
		return modelMapper.map(theatre, TheatresDto.class);
	}

	@Override
	public List<TheatresDto> getAllTheatre() {
		List<Theatres> allTheatres = theatresRepository.findAll();
		return allTheatres.stream().map(t->modelMapper.map(t, TheatresDto.class)).toList();
	}

	@Override
	public void deleteTheatre(Integer id) {
		Theatres theatre = theatresRepository.findById(id).orElseThrow(()->new RuntimeException("Id not Found"));
		theatresRepository.delete(theatre);
		
	}

}
