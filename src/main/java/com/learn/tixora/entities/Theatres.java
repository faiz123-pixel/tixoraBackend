package com.learn.tixora.entities;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Theatres {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer id;
	
	@Column(nullable = false,unique = true)
	private String name;
	
	@Column(nullable = false)
	private String cityName;
	
	@Column(nullable = false,columnDefinition = "TEXT")
	private String address;
	
	@OneToMany(mappedBy = "theatre")
	@JsonIgnore
	private List<Screens> screens;
	
	

}
