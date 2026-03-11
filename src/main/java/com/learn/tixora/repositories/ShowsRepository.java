package com.learn.tixora.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.learn.tixora.entities.Shows;

public interface ShowsRepository extends JpaRepository<Shows, Integer>{

}
