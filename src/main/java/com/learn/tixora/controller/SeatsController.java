package com.learn.tixora.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.learn.tixora.dtos.SeatsDto;
import com.learn.tixora.services.SeatsService;

@RestController
@RequestMapping("/seats")
@CrossOrigin
public class SeatsController {

    @Autowired
    private SeatsService seatsService;

    @PostMapping
    public ResponseEntity<SeatsDto> addSeat(@RequestBody SeatsDto seatsDto) {

        SeatsDto savedSeat = seatsService.addSeat(seatsDto);
        return new ResponseEntity<>(savedSeat, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SeatsDto> getSeatById(@PathVariable Integer id) {

        return ResponseEntity.ok(seatsService.getSeatById(id));
    }

    @GetMapping
    public ResponseEntity<List<SeatsDto>> getAllSeats() {

        return ResponseEntity.ok(seatsService.getAllSeats());
    }

    @PutMapping("/{id}")
    public ResponseEntity<SeatsDto> updateSeat(
            @RequestBody SeatsDto seatsDto,
            @PathVariable Integer id) {

        return ResponseEntity.ok(seatsService.updateSeat(seatsDto, id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteSeat(@PathVariable Integer id) {

        seatsService.deleteSeat(id);

        Map<String, String> response = new HashMap<>();
        response.put("message", "Seat deleted successfully");
        response.put("status", "success");

        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/shows/{showId}")
    public List<SeatsDto> getSeatsByShow(@PathVariable Integer showId) {

        return seatsService.getSeatsByShow(showId);
    }
    
    @PostMapping("/names")
    public List<String> getSeatNames(@RequestBody List<Integer> seatIds) {
        return seatsService.getSeatNames(seatIds);
    }
    
}