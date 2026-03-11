package com.learn.tixora.dtos;

import com.learn.tixora.entities.Bookings;
import com.learn.tixora.entities.Seats;
import com.learn.tixora.entities.Shows;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookingSeatsDto {
	
	private Integer id;
	private Bookings booking;
	private Shows show;
	private Seats seat;
	private Integer price;

}
