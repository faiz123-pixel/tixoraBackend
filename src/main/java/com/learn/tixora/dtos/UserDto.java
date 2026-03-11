package com.learn.tixora.dtos;

import java.util.List;

import com.learn.tixora.entities.Bookings;
import com.learn.tixora.entities.Role;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {
	
	private Integer id;
	private String name;
	private String mobileNo;
	private String password;
	private Role role;
	private List<Bookings> bookings;

}
