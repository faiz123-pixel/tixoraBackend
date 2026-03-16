package com.learn.tixora.entities;

import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.annotations.CurrentTimestamp;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.learn.tixora.enums.BookingStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Bookings {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer id;
	
	@Column(nullable = false)
	private Integer totalAmount;
	
	@Enumerated(EnumType.STRING)
	private BookingStatus status;

	@Column(nullable = false)
	@CurrentTimestamp
	private LocalDateTime dateTime;
	
	@ManyToOne
	private User user;
	
	@ManyToOne
	private Shows show;
	
	@OneToMany(mappedBy = "booking")
	@JsonIgnore
	private List<BookingSeats> bookingSeats;
	
	@OneToOne(mappedBy = "booking")
	@JsonIgnore
	private Payments payment;
}
