package com.learn.tixora.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.learn.tixora.dtos.BookingsDto;
import com.learn.tixora.services.BookingService;

@RestController
@RequestMapping("/bookings")
@CrossOrigin
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @PostMapping
    public ResponseEntity<BookingsDto> addBooking(@RequestBody BookingsDto bookingsDto) {

        BookingsDto savedBooking = bookingService.addBooking(bookingsDto);
        return new ResponseEntity<>(savedBooking, HttpStatus.CREATED);
    }
    
    @PostMapping("/createBooking")
    public BookingsDto createBooking(
            @RequestParam Integer userId,
            @RequestParam Integer showId,
            @RequestBody List<Integer> seatIds) {

        return bookingService.createBooking(userId, showId, seatIds);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookingsDto> getBookingById(@PathVariable Integer id) {

        return ResponseEntity.ok(bookingService.getBookingById(id));
    }

    @GetMapping
    public ResponseEntity<List<BookingsDto>> getAllBookings() {

        return ResponseEntity.ok(bookingService.getAllBookings());
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookingsDto> updateBooking(
            @RequestBody BookingsDto bookingsDto,
            @PathVariable Integer id) {

        return ResponseEntity.ok(bookingService.updateBooking(bookingsDto, id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteBooking(@PathVariable Integer id) {

        bookingService.deleteBooking(id);

        Map<String, String> response = new HashMap<>();
        response.put("message", "Booking deleted successfully");
        response.put("status", "success");

        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/user/{userId}")
    public List<BookingsDto> getUserBookings(@PathVariable Integer userId) {

        return bookingService.getBookingsByUser(userId);

    }
}