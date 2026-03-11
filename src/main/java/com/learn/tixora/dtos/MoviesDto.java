package com.learn.tixora.dtos;

import java.time.LocalDate;
import java.util.List;

import com.learn.tixora.entities.Shows;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MoviesDto {
	
	private Integer id;
	private String title;
	private String description;
	private Integer duration;
	private String language;
	private String genre;
	private LocalDate releaseDate;
	private String posterUrl;
	private List<Shows> shows;

}
