package com.learn.tixora.services;

import java.util.List;
import com.learn.tixora.dtos.SeatsDto;

public interface SeatsService {

    SeatsDto addSeat(SeatsDto seatsDto);

    SeatsDto updateSeat(SeatsDto seatsDto, Integer id);

    SeatsDto getSeatById(Integer id);

    List<SeatsDto> getAllSeats();

    void deleteSeat(Integer id);
}