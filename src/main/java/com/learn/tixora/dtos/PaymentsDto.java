package com.learn.tixora.dtos;

import java.time.LocalDateTime;

import com.learn.tixora.entities.Bookings;
import com.learn.tixora.enums.PaymentMethod;
import com.learn.tixora.enums.PaymentStatus;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaymentsDto {
	
	private Integer id;
	private PaymentMethod paymentMethod;
	private String transactionId;
	private PaymentStatus paymentStatus;
	private LocalDateTime paidAt;
	private Bookings booking;


}
