package com.learn.tixora.services;

import java.util.List;
import com.learn.tixora.dtos.BookingsDto;

public interface BookingService {

    BookingsDto addBooking(BookingsDto bookingsDto);

    BookingsDto updateBooking(BookingsDto bookingsDto, Integer id);

    BookingsDto getBookingById(Integer id);

    List<BookingsDto> getAllBookings();

    void deleteBooking(Integer id);
}