package com.learn.tixora.services;

import java.util.List;
import com.learn.tixora.dtos.BookingSeatsDto;

public interface BookingSeatsService {

    BookingSeatsDto addBookingSeat(BookingSeatsDto bookingSeatsDto);

    BookingSeatsDto updateBookingSeat(BookingSeatsDto bookingSeatsDto, Integer id);

    BookingSeatsDto getBookingSeatById(Integer id);

    List<BookingSeatsDto> getAllBookingSeats();
    
    public List<Integer> getBookedSeatIds(Integer showId);

    void deleteBookingSeat(Integer id);
}