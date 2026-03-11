package com.learn.tixora.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MessageDto {

	private Integer id;
	
	private String name;
	private String email;
	private String text;
	
}
