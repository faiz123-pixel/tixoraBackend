package com.learn.tixora.entities;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.learn.tixora.enums.SeatType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Seats {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer id;
	
	@Column(nullable = false,length = 10)
	private String seatNumber;
	
	@Enumerated(EnumType.STRING)
	private SeatType seatType;
	
	@ManyToOne
	@JoinColumn(name = "screen_id")
	private Screens screen;
	
	@OneToMany(mappedBy = "seat")
	@JsonIgnore
	private List<BookingSeats> bookingSeats;

}
