package com.learn.tixora.controller;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.learn.tixora.dtos.UserDto;
import com.learn.tixora.entities.User;
import com.learn.tixora.security.LoginRequest;
import com.learn.tixora.security.LoginResponse;
import com.learn.tixora.security.jwt.JwtUtils;

@RestController
@CrossOrigin
@RequestMapping("/auth")
public class AuthController {
	
	@Autowired
	private ModelMapper modelMapper;

	@Autowired
	private JwtUtils jwtUtils;
	
	@Autowired
	private AuthenticationManager authenticationManager;

	
	@PostMapping("/login")
	public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest)
	{
		String mobileNo=loginRequest.getMobileNo();
		String password = loginRequest.getPassword();
		
		Authentication authenticate=null;
		
		try {
			authenticate = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(mobileNo, password));
		} catch (BadCredentialsException badCredentialsException) {
			System.out.println("Bad Credentials");
		}
		
		SecurityContextHolder.getContext().setAuthentication(authenticate);
		
		User user =(User) authenticate.getPrincipal();
		
		String token = jwtUtils.generateTokenFromUsername(user);
		
		LoginResponse loginResponse = new LoginResponse();
		
		loginResponse.setToken(token);
		
		UserDto userDto = modelMapper.map(user, UserDto.class);
		
		loginResponse.setUserDto(userDto);
		
		return new ResponseEntity<LoginResponse>(loginResponse,HttpStatus.OK);
		
	}
	
	
}
