package com.learn.tixora.entities;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class User implements UserDetails{
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer id;

	@Column(length = 50, nullable = false)
	private String name;
	
	@Column(length = 10, nullable = false, unique = true)
	private String mobileNo;
	
	@Column(nullable = false)
	private String password;
	
	@ManyToOne
	private Role role;
	
	@OneToMany(mappedBy = "user")
	@JsonIgnore
	private List<Bookings> bookings;

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		return Arrays.asList(new SimpleGrantedAuthority(role.getUserRole().toString()));
	}

	@Override
	public String getUsername() {
		
		return mobileNo;
	}
	
	@Override
	public String getPassword() {
		
		return password;
	}

}
