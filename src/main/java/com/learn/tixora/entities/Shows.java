package com.learn.tixora.entities;

import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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
public class Shows {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer id;
	
	@Column(nullable = false)
	private LocalDateTime showTime;
	
	@Column(nullable = false)
	private Integer basePrice;
	
	@ManyToOne
	@JoinColumn(name = "movie_id")
	private Movies movie;
	
	@ManyToOne
	@JoinColumn(name = "screen_id")
	private Screens screen;
	
	@JsonIgnore
	@OneToMany(mappedBy = "show")
	private List<Bookings> bookings;
	
	@JsonIgnore
	@OneToMany(mappedBy = "show")
	private List<BookingSeats> bookingSeats;

}
