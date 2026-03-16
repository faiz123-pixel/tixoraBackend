package com.learn.tixora.services.impl;

import java.util.ArrayList;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.learn.tixora.controller.BookingController;
import com.learn.tixora.dtos.BookingsDto;
import com.learn.tixora.entities.BookingSeats;
import com.learn.tixora.entities.Bookings;
import com.learn.tixora.entities.Seats;
import com.learn.tixora.entities.Shows;
import com.learn.tixora.entities.User;
import com.learn.tixora.enums.BookingStatus;
import com.learn.tixora.repositories.BookingSeatsRepository;
import com.learn.tixora.repositories.BookingsRepository;
import com.learn.tixora.repositories.SeatsRepository;
import com.learn.tixora.repositories.ShowsRepository;
import com.learn.tixora.repositories.UserRepository;
import com.learn.tixora.services.BookingService;

@Service
public class BookingServiceImpl implements BookingService {

    @Autowired
    private BookingsRepository bookingRepository;
    
    @Autowired 
    private BookingSeatsRepository bookingSeatsRepo;
    
    @Autowired
    private ShowsRepository showsRepository;
    
    @Autowired
    private SeatsRepository seatsRepository;
    
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ModelMapper modelMapper;

    
    /* ⭐ Create booking when payment happens */
    @Override
    public BookingsDto createBooking(Integer userId, Integer showId, List<Integer> seatIds) {

        User user = userRepository.findById(userId).orElseThrow();
        Shows show = showsRepository.findById(showId).orElseThrow();

        int totalAmount = 0;
        List<BookingSeats> bookingSeatsList = new ArrayList<>();

        // Create booking entity
        Bookings booking = new Bookings();
        booking.setUser(user);
        booking.setShow(show);
        booking.setStatus(BookingStatus.CONFIRMED);

        // Create BookingSeats and calculate total
        for (Integer seatId : seatIds) {
            Seats seat = seatsRepository.findById(seatId).orElseThrow();

            BookingSeats bs = new BookingSeats();
            bs.setBooking(booking);
            bs.setShow(show);
            bs.setSeat(seat);
            bs.setPrice(show.getBasePrice());

            totalAmount += show.getBasePrice();
            bookingSeatsList.add(bs);
        }

        booking.setTotalAmount(totalAmount);

        // Save booking first
        booking = bookingRepository.save(booking);

        // Save seats after booking is persisted
        for (BookingSeats bs : bookingSeatsList) {
            bookingSeatsRepo.save(bs);
        }

        // Prepare DTO
        BookingsDto dto = new BookingsDto();
        dto.setId(booking.getId());
        dto.setTotalAmount(totalAmount);
        dto.setStatus(booking.getStatus());
        dto.setUser(user);
        dto.setShow(show);
        dto.setBookingSeats(bookingSeatsList);

        return dto;
    }

    @Override
    public BookingsDto addBooking(BookingsDto bookingsDto) {

        Bookings booking = modelMapper.map(bookingsDto, Bookings.class);
        booking.setStatus(BookingStatus.CONFIRMED);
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
    
    @Override
    public List<BookingsDto> getBookingsByUser(Integer userId) {

    	User user = userRepository.findById(userId).orElseThrow();
    	
        List<Bookings> bookings = bookingRepository.findByUser(user);

        return bookings.stream()
                .map(b -> modelMapper.map(b, BookingsDto.class))
                .toList();
    }
}