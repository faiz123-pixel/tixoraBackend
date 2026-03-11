package com.learn.tixora.services.impl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.learn.tixora.dtos.PaymentsDto;
import com.learn.tixora.entities.Payments;
import com.learn.tixora.repositories.PaymentsRepository;
import com.learn.tixora.services.PaymentsService;

@Service
public class PaymentsServiceImpl implements PaymentsService {

    @Autowired
    private PaymentsRepository paymentsRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public PaymentsDto addPayment(PaymentsDto paymentsDto) {

        Payments payment = modelMapper.map(paymentsDto, Payments.class);
        Payments savedPayment = paymentsRepository.save(payment);

        return modelMapper.map(savedPayment, PaymentsDto.class);
    }

    @Override
    public PaymentsDto updatePayment(PaymentsDto paymentsDto, Integer id) {


        return null;
    }

    @Override
    public PaymentsDto getPaymentById(Integer id) {

        Payments payment = paymentsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        return modelMapper.map(payment, PaymentsDto.class);
    }

    @Override
    public List<PaymentsDto> getAllPayments() {

        List<Payments> payments = paymentsRepository.findAll();

        return payments.stream()
                .map(payment -> modelMapper.map(payment, PaymentsDto.class))
                .toList();
    }

    @Override
    public void deletePayment(Integer id) {

        Payments payment = paymentsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        paymentsRepository.delete(payment);
    }
}