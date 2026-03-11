package com.learn.tixora.dtos;

import java.util.List;

import com.learn.tixora.entities.Screens;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class TheatresDto {
	
	private Integer id;
	private String name;
	private String cityName;
	private String address;
	private List<Screens> screens;

}
