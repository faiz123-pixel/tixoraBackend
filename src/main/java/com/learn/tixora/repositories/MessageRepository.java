package com.learn.tixora.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.learn.tixora.entities.Message;

public interface MessageRepository extends JpaRepository<Message, Integer> {

}
