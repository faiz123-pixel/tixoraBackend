package com.learn.tixora.entities;

import java.time.LocalDate;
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
public class Movies {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer id;
	
	@Column(nullable = false,length = 150)
	private String title;
	
	@Column(nullable = false,columnDefinition = "TEXT")
	private String description;
	
	private Integer duration;
	
	@Column(nullable = false,length = 50)
	private String language;
	
	@Column(nullable = false,length = 100)
	private String genre;
	
	@Column(name = "release_date")
	private LocalDate releaseDate;
	
	@Column(nullable = false)
	private String posterUrl;
	
	@OneToMany(mappedBy = "movie")
	@JsonIgnore
	private List<Shows> shows;
	
}
