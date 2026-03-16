package com.learn.tixora.services.impl;

import java.util.ArrayList;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.learn.tixora.dtos.ScreensDto;
import com.learn.tixora.entities.Screens;
import com.learn.tixora.entities.Seats;
import com.learn.tixora.entities.Theatres;
import com.learn.tixora.enums.SeatType;
import com.learn.tixora.repositories.ScreensRepository;
import com.learn.tixora.repositories.SeatsRepository;
import com.learn.tixora.repositories.TheatresRepository;
import com.learn.tixora.services.ScreensService;

import jakarta.transaction.Transactional;

@Service
public class ScreensServiceImpl implements ScreensService {

    private final TheatresRepository theatresRepository;

    @Autowired
    private ScreensRepository screensRepository;
    
    @Autowired
    private SeatsRepository seatsRepository;
    
    @Autowired
    private ModelMapper modelMapper;

    ScreensServiceImpl(TheatresRepository theatresRepository) {
        this.theatresRepository = theatresRepository;
    }

    @Override
    public ScreensDto addScreen(ScreensDto screensDto) {

        Screens screen = modelMapper.map(screensDto, Screens.class);
        
        Theatres theatres = theatresRepository.findById(screensDto.getTheatreId()).orElseThrow(()->new RuntimeException("Theatre not found"));
        
        screen.setTheatre(theatres);
        Screens savedScreen = screensRepository.save(screen);
        
        

        ScreensDto dto = modelMapper.map(savedScreen, ScreensDto.class);
        
        dto.setTheatreId(theatres.getId());
        
        List<Seats> seatsList = new ArrayList<>();

        int totalSeats = screen.getTotalSeats();
        int seatsPerRow = 14;
        int rows = totalSeats / seatsPerRow;

        for (int r = 0; r < rows; r++) {

            char row = (char) ('A' + r);

            for (int s = 1; s <= seatsPerRow; s++) {

                Seats seat = new Seats();
                seat.setSeatNumber(row + String.valueOf(s));
                seat.setSeatType(SeatType.SILVER); // default
                seat.setScreen(savedScreen);

                seatsList.add(seat);
            }
        }

        seatsRepository.saveAll(seatsList);
        return dto;
        
    }

    @Override
    @Transactional
    public ScreensDto updateScreen(ScreensDto screensDto, Integer id) {

        Screens screens = screensRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Screen not found"));

        screens.setName(screensDto.getName());
        screens.setTotalSeats(screensDto.getTotalSeats());

        Theatres theatre = theatresRepository.findById(screensDto.getTheatreId())
                .orElseThrow(() -> new RuntimeException("Theatre not found"));

        screens.setTheatre(theatre);

        Screens updatedScreen = screensRepository.save(screens);

        /* 🪑 Update Seats */
        seatsRepository.deleteByScreenId(updatedScreen.getId());

        List<Seats> seatsList = new ArrayList<>();

        int totalSeats = updatedScreen.getTotalSeats();
        int seatsPerRow = 14;
        int rows = totalSeats / seatsPerRow;

        for (int r = 0; r < rows; r++) {

            char row = (char) ('A' + r);

            for (int s = 1; s <= seatsPerRow; s++) {

                Seats seat = new Seats();
                seat.setSeatNumber(row + String.valueOf(s));
                seat.setSeatType(SeatType.SILVER);
                seat.setScreen(updatedScreen);

                seatsList.add(seat);
            }
        }

        seatsRepository.saveAll(seatsList);

        ScreensDto dto = modelMapper.map(updatedScreen, ScreensDto.class);
        dto.setTheatreId(theatre.getId());

        return dto;
    }

    @Override
    public ScreensDto getScreenById(Integer id) {

        Screens screen = screensRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Screen not found"));

        ScreensDto dto = modelMapper.map(screen, ScreensDto.class);
        dto.setTheatreId(screen.getTheatre().getId());

        return dto;
    }

    @Override
    public List<ScreensDto> getAllScreens() {

        List<Screens> screens = screensRepository.findAll();

        return screens.stream().map(screen -> {
            ScreensDto dto = modelMapper.map(screen, ScreensDto.class);
            dto.setTheatreId(screen.getTheatre().getId());
            return dto;
        }).toList();
    }
    
    @Override
    public List<ScreensDto> getAllScreensByTheatre(Integer theatreId) {

        Theatres theatre = theatresRepository.findById(theatreId)
                .orElseThrow(() -> new RuntimeException("Theatre not found"));

        List<Screens> screens = screensRepository.findByTheatre(theatre);

        return screens.stream().map(screen -> {
            ScreensDto dto = modelMapper.map(screen, ScreensDto.class);
            dto.setTheatreId(screen.getTheatre().getId());
            return dto;
        }).toList();
    }

    @Override
    public void deleteScreen(Integer id) {

        Screens screen = screensRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Screen not found"));

        screensRepository.delete(screen);
    }
}