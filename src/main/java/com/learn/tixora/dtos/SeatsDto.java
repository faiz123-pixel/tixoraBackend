package com.learn.tixora.dtos;

import java.util.List;

import com.learn.tixora.entities.BookingSeats;
import com.learn.tixora.entities.Screens;
import com.learn.tixora.enums.SeatType;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class SeatsDto {
	
	private Integer id;
	private String seatNumber;
	private SeatType seatType;
	private Screens screen;
	private List<BookingSeats> bookingSeats;

}
