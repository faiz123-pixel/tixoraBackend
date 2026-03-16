package com.learn.tixora.services.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.learn.tixora.dtos.SeatsDto;
import com.learn.tixora.entities.Seats;
import com.learn.tixora.entities.Shows;
import com.learn.tixora.repositories.SeatsRepository;
import com.learn.tixora.repositories.ShowsRepository;
import com.learn.tixora.services.SeatsService;

@Service
public class SeatsServiceImpl implements SeatsService {

    @Autowired
    private SeatsRepository seatsRepository;
    
    @Autowired
    private ShowsRepository showsRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public SeatsDto addSeat(SeatsDto seatsDto) {

        Seats seat = modelMapper.map(seatsDto, Seats.class);
        Seats savedSeat = seatsRepository.save(seat);

        return modelMapper.map(savedSeat, SeatsDto.class);
    }

    @Override
    public SeatsDto updateSeat(SeatsDto seatsDto, Integer id) {


        return null;
    }

    @Override
    public SeatsDto getSeatById(Integer id) {

        Seats seat = seatsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Seat not found"));

        return modelMapper.map(seat, SeatsDto.class);
    }

    @Override
    public List<SeatsDto> getAllSeats() {

        List<Seats> seats = seatsRepository.findAll();

        return seats.stream()
                .map(seat -> modelMapper.map(seat, SeatsDto.class))
                .toList();
    }

    @Override
    public void deleteSeat(Integer id) {

        Seats seat = seatsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Seat not found"));

        seatsRepository.delete(seat);
    }

    @Override
    public List<SeatsDto> getSeatsByShow(Integer showId) {

        Shows show = showsRepository.findById(showId)
                .orElseThrow(() -> new RuntimeException("Show not found"));

        Integer screenId = show.getScreen().getId();

        List<Seats> seats = seatsRepository.findByScreenId(screenId);

        return seats.stream()
                .map(seat -> modelMapper.map(seat, SeatsDto.class))
                .collect(Collectors.toList());
    }
    
    @Override
    public List<String> getSeatNames(List<Integer> seatIds) {

        List<Seats> seats = seatsRepository.findByIdIn(seatIds);

        List<String> seatNames = new ArrayList<>();

        for (Seats seat : seats) {
            seatNames.add(seat.getSeatNumber());
        }

        return seatNames;
    }
}