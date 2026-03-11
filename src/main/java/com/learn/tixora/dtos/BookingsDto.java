package com.learn.tixora.dtos;

import java.time.LocalDateTime;
import java.util.List;

import com.learn.tixora.entities.BookingSeats;
import com.learn.tixora.entities.Payments;
import com.learn.tixora.entities.Shows;
import com.learn.tixora.entities.User;
import com.learn.tixora.enums.BookingStatus;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookingsDto {
	
	private Integer id;
	private Integer totalAmount;
	private BookingStatus status;
	private LocalDateTime dateTime;
	private User user;
	private Shows show;
	private List<BookingSeats> bookingSeats;
	private Payments payment;

}
