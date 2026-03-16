package com.learn.tixora.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.learn.tixora.dtos.BookingSeatsDto;
import com.learn.tixora.entities.BookingSeats;
import com.learn.tixora.entities.Seats;
import com.learn.tixora.repositories.BookingSeatsRepository;
import com.learn.tixora.services.BookingSeatsService;

@RestController
@RequestMapping("/bookingSeats")
@CrossOrigin
public class BookingSeatsController {

    @Autowired
    private BookingSeatsService bookingSeatsService;
    
    @Autowired
    private BookingSeatsRepository bookingSeatsRepository;

    @PostMapping
    public ResponseEntity<BookingSeatsDto> addBookingSeat(@RequestBody BookingSeatsDto bookingSeatsDto) {

        BookingSeatsDto savedSeat = bookingSeatsService.addBookingSeat(bookingSeatsDto);
        return new ResponseEntity<BookingSeatsDto>(savedSeat, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookingSeatsDto> getBookingSeatById(@PathVariable Integer id) {

        return ResponseEntity.ok(bookingSeatsService.getBookingSeatById(id));
    }

    @GetMapping
    public ResponseEntity<List<BookingSeatsDto>> getAllBookingSeats() {

        return ResponseEntity.ok(bookingSeatsService.getAllBookingSeats());
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookingSeatsDto> updateBookingSeat(
            @RequestBody BookingSeatsDto bookingSeatsDto,
            @PathVariable Integer id) {

        return null;
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteBookingSeat(@PathVariable Integer id) {

        bookingSeatsService.deleteBookingSeat(id);

        Map<String, String> response = new HashMap<>();
        response.put("message", "Seat deleted successfully");
        response.put("status", "success");

        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/shows/{showId}")
    public List<Integer> getBookedSeats(@PathVariable Integer showId) {
        return bookingSeatsService.getBookedSeatIds(showId);
    }
    
    @PostMapping("/getSeatNames")
    public List<BookingSeats> getSeatNames(@RequestBody List<Integer> seatIds){
        return bookingSeatsRepository.findAllById(seatIds);
    }
}