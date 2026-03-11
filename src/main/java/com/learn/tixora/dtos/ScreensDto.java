package com.learn.tixora.dtos;

import java.util.List;

import com.learn.tixora.entities.Seats;
import com.learn.tixora.entities.Shows;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ScreensDto {
	
	private Integer id;
	private String name;
	private Integer totalSeats;
	private Integer theatreId;
	private List<Shows> shows;
	private List<Seats> seats;

}
