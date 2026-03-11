package com.learn.tixora.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.learn.tixora.entities.Payments;

public interface PaymentsRepository extends JpaRepository<Payments, Integer> {

}
