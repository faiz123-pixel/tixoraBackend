package com.learn.tixora.dtos;

import java.time.LocalDateTime;
import java.util.List;

import com.learn.tixora.entities.BookingSeats;
import com.learn.tixora.entities.Bookings;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class ShowsDto {
	
	private Integer id;
	private LocalDateTime showTime;
	private Integer basePrice;
	
	private Integer movieId;
    private Integer screenId;
	
	private List<Bookings> bookings;
	private List<BookingSeats> bookingSeats;

}
