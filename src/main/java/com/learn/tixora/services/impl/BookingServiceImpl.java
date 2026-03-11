package com.learn.tixora.services.impl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.learn.tixora.dtos.BookingsDto;
import com.learn.tixora.entities.Bookings;
import com.learn.tixora.repositories.BookingsRepository;
import com.learn.tixora.services.BookingService;

@Service
public class BookingServiceImpl implements BookingService {

    @Autowired
    private BookingsRepository bookingRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public BookingsDto addBooking(BookingsDto bookingsDto) {

        Bookings booking = modelMapper.map(bookingsDto, Bookings.class);
        Bookings savedBooking = bookingRepository.save(booking);

        return modelMapper.map(savedBooking, BookingsDto.class);
    }

    @Override
    public BookingsDto updateBooking(BookingsDto bookingsDto, Integer id) {

        

        return null;
    }

    @Override
    public BookingsDto getBookingById(Integer id) {

        Bookings booking = bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        return modelMapper.map(booking, BookingsDto.class);
    }

    @Override
    public List<BookingsDto> getAllBookings() {

        List<Bookings> bookings = bookingRepository.findAll();

        return bookings.stream()
                .map(b -> modelMapper.map(b, BookingsDto.class))
                .toList();
    }

    @Override
    public void deleteBooking(Integer id) {

        Bookings booking = bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        bookingRepository.delete(booking);
    }
}