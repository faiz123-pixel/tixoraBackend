package com.learn.tixora.services.impl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.learn.tixora.dtos.BookingSeatsDto;
import com.learn.tixora.entities.BookingSeats;
import com.learn.tixora.entities.Shows;
import com.learn.tixora.repositories.BookingSeatsRepository;
import com.learn.tixora.repositories.ShowsRepository;
import com.learn.tixora.services.BookingSeatsService;

@Service
public class BookingSeatsServiceImpl implements BookingSeatsService {

    @Autowired
    private BookingSeatsRepository bookingSeatsRepository;

    @Autowired
    private ModelMapper modelMapper;
    
    @Autowired
    private ShowsRepository showsRepository;

    @Override
    public BookingSeatsDto addBookingSeat(BookingSeatsDto bookingSeatsDto) {

        BookingSeats seat = modelMapper.map(bookingSeatsDto, BookingSeats.class);
        BookingSeats savedSeat = bookingSeatsRepository.save(seat);

        return modelMapper.map(savedSeat, BookingSeatsDto.class);
    }

    @Override
    public BookingSeatsDto updateBookingSeat(BookingSeatsDto bookingSeatsDto, Integer id) {

    	BookingSeats bookingSeats = bookingSeatsRepository.findById(id).orElseThrow(()->new RuntimeException("Not found"));
    	bookingSeats.setBooking(bookingSeatsDto.getBooking());
    	bookingSeats.setShow(bookingSeatsDto.getShow());
    	bookingSeats.setSeat(bookingSeatsDto.getSeat());
    	bookingSeats.setPrice(bookingSeatsDto.getPrice());
    	BookingSeats savedBookingSeat = bookingSeatsRepository.save(bookingSeats);
    	
        return modelMapper.map(savedBookingSeat, BookingSeatsDto.class);
    }

    @Override
    public BookingSeatsDto getBookingSeatById(Integer id) {

        BookingSeats seat = bookingSeatsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Seat not found"));

        return modelMapper.map(seat, BookingSeatsDto.class);
    }

    @Override
    public List<BookingSeatsDto> getAllBookingSeats() {

        List<BookingSeats> seats = bookingSeatsRepository.findAll();

        return seats.stream()
                .map(seat -> modelMapper.map(seat, BookingSeatsDto.class))
                .toList();
    }

    @Override
    public void deleteBookingSeat(Integer id) {

        BookingSeats seat = bookingSeatsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Seat not found"));

        bookingSeatsRepository.delete(seat);
    }

	@Override
	public List<Integer> getBookedSeatIds(Integer showId) {
		Shows shows = showsRepository.findById(showId).orElseThrow(()->new RuntimeException("Show not found"));
		
		List<BookingSeats> bookingSeats = bookingSeatsRepository.findByShow(shows);

	    return bookingSeats.stream()
	            .map(bs -> bs.getSeat().getId())
	            .toList();
	}
}